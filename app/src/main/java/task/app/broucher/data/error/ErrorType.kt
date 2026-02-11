package task.app.broucher.data.error

/** Represents different types of errors that can occur in the app */
sealed class ErrorType {
    data object Network : ErrorType()
    data object Unauthorized : ErrorType()
    data object Forbidden : ErrorType()
    data object NotFound : ErrorType()
    data object Server : ErrorType()
    data object Parsing : ErrorType()
    data object Unknown : ErrorType()
}