package com.example.interview1.core.presentation

import com.example.interview1.core.domain.APIError
import com.example.interview1.core.domain.APIFailure
import com.example.interview1.core.domain.BusinessError
import com.example.interview1.core.domain.DataError
import com.example.interview1.core.domain.NetworkError
import com.example.interview1.core.domain.NetworkFailure
import com.example.interview1.core.domain.AppError

/** Single place that turns any domain error/failure into user-facing text. */
fun AppError.toUserMessage(): String = when (this) {
    NetworkError.NoInternetError -> "No internet connection"
    NetworkError.TimeoutError -> "The request timed out"
    NetworkError.ConnectionError -> "Couldn't connect to the server"
    NetworkError.EmptyResponseError, NetworkFailure.EmptyResponseFailure -> "The server returned no data"
    NetworkFailure.MalformedJsonFailure -> "Received an unexpected response"
    NetworkFailure.IOFailure -> "Network problem, please try again"
    is APIError.UnAuthenticatedError -> "Please sign in again"
    is APIFailure.NotFoundFailure -> "Not found"
    is APIFailure -> "Server error ($code)"
    is DataError.BadDataErrorWithMessage -> message
    is DataError.NotFoundError -> message
    is BusinessError.ValidationError -> message
    else -> "Something went wrong"
}
