package com.nagarro.cleanarch.data.network

import com.nagarro.cleanarch.data.apidata.UserApiResponse
import com.nagarro.cleanarch.presentation.login.event.LoginEvent
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NetworkRepo {
    fun getUserData(onLoginClicked: LoginEvent.OnLoginClicked): Flow<Response<UserApiResponse>> =
        flow {
            emit(Response.Loading(isLoading = true))
            delay(1000L)
            emit(Response.Loading(isLoading = false))
            if (onLoginClicked.email != null && onLoginClicked.password != null) {
                emit(
                    Response.Success(
                        data = UserApiResponse("Singh", "Taranmeet")
                    )
                )
            } else {
                emit(Response.Error("Invalid Credentials"))
            }
        }
}