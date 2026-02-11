package task.app.broucher.data.network

import task.app.broucher.data.error.ErrorType


/** Represents the result of a network operation */
sealed class NetworkResult<out T> {
    /** Loading state, emitted when the request is in progress */
    data object Loading : NetworkResult<Nothing>()

    /** Success state with data returned from network */
    data class Success<T>(val data: T) : NetworkResult<T>()


    /** Error state with a mapped error type */
    data class Error(val error: ErrorType) : NetworkResult<Nothing>()
}