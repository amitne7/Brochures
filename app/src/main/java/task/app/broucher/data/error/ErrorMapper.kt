package task.app.broucher.data.error

import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
/**
 * Maps exceptions to a corresponding [ErrorType]
 */
object ErrorMapper {
    fun map(throwable: Throwable): ErrorType {
        return when (throwable) {
            is IOException -> ErrorType.Network
            is HttpException -> {
                when (throwable.code()) {
                    401 -> ErrorType.Unauthorized
                    403 -> ErrorType.Forbidden
                    404 -> ErrorType.NotFound
                    500 -> ErrorType.Server
                    else -> ErrorType.Unknown
                }
            }
            is SerializationException -> ErrorType.Parsing
            else -> ErrorType.Unknown
        }
    }
}