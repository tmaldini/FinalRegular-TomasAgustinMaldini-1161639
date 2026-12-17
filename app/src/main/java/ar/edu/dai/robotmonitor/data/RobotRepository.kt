package ar.edu.dai.robotmonitor.data

import android.content.Context
import ar.edu.dai.robotmonitor.domain.ResultadoActualizacion
import ar.edu.dai.robotmonitor.domain.ResultadoSolicitud
import ar.edu.dai.robotmonitor.domain.Robot
import ar.edu.dai.robotmonitor.local.RobotDao
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.mock.OperatorSource
import ar.edu.dai.robotmonitor.remote.ApiClient
import ar.edu.dai.robotmonitor.remote.RobotDto
import com.google.gson.JsonParseException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

/** Contrato que ve el ViewModel: no sabe nada de Retrofit, Room ni del mock. */
interface RobotRepository {
    val robots: Flow<List<Robot>>
    val ultimaSincronizacion: Flow<Long?>
    suspend fun actualizar(): ResultadoActualizacion
    suspend fun solicitarOperacion(id: String): ResultadoSolicitud
    suspend fun consultarOperador(): String
}

class DefaultRobotRepository(
    private val client: ApiClient,
    private val dao: RobotDao
) : RobotRepository {

    // Room es la fuente de verdad: la pantalla siempre ve lo que está guardado.
    override val robots: Flow<List<Robot>> =
        dao.observarTodos().map { lista -> lista.map { it.toDomain() } }

    override val ultimaSincronizacion: Flow<Long?> = dao.observarUltimaSincronizacion()

    override suspend fun actualizar(): ResultadoActualizacion = try {
        val flota = client.api.obtenerRobots()                       // representación completa
        dao.reemplazarFlota(flota.map { it.toEntity() }, System.currentTimeMillis())
        ResultadoActualizacion.Exito                                 // lista vacía = flota vacía
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        // Un fallo NO toca la base: se conserva la última flota válida.
        ResultadoActualizacion.Fallo(mensajeDeError(e))
    }

    override suspend fun solicitarOperacion(id: String): ResultadoSolicitud = try {
        val respuesta = client.api.solicitarOperacion(id)
        if (respuesta.accepted) ResultadoSolicitud.Aceptada(respuesta.detail)
        else ResultadoSolicitud.Rechazada(respuesta.detail)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        // Sin respuesta (o respuesta inválida): no sabemos si el gateway la aceptó.
        ResultadoSolicitud.Desconocida(mensajeDeError(e))
    }

    override suspend fun consultarOperador(): String = try {
        val publico = client.operatorSource() == OperatorSource.PUBLIC
        val origen = if (publico) "HTTPS público" else "Mock local"
        val api = if (publico) client.publicOperator else client.mockOperator
        val ficha = api.consultarOperador()
        "$origen: ${ficha.name} (${ficha.username})"
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        "No se pudo consultar el operador: ${mensajeDeError(e)}"
    }

    private fun mensajeDeError(e: Exception): String = when (e) {
        is SocketTimeoutException -> "tiempo de espera agotado"
        is HttpException -> "el servidor respondió ${e.code()}"
        is JsonParseException -> "respuesta con formato inválido"
        is IOException -> "sin comunicación (${e.message})"
        else -> "error inesperado (${e.javaClass.simpleName})"
    }
}

private fun RobotDto.toEntity() = RobotEntity(id, name, sector, battery, status, updatedAt)
private fun RobotEntity.toDomain() = Robot(id, name, sector, battery, status, updatedAt)

/** Arma las dependencias una sola vez por proceso (un Retrofit, una base). */
object AppGraph {
    @Volatile private var repository: RobotRepository? = null

    fun repository(context: Context): RobotRepository = repository ?: synchronized(this) {
        repository ?: DefaultRobotRepository(
            ApiClient(MockSettings(context.applicationContext)),
            RobotDatabase.get(context).robotDao()
        ).also { repository = it }
    }
}