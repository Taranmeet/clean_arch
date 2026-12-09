package com.nagarro.cleanarch.domain.usecase

import com.nagarro.cleanarch.presentation.login.uidata.UserModel
import com.nagarro.cleanarch.data.network.NetworkRepo
import com.nagarro.cleanarch.data.network.Response
import com.nagarro.cleanarch.presentation.login.event.LoginEvent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserDetailsUsecase {

    fun getUserDetails(onLoginClicked: LoginEvent.OnLoginClicked): Flow<Response<UserModel>> {
        return NetworkRepo().getUserData(onLoginClicked).map { response ->
            when (response) {
                is Response.Success -> {
                    val data = response.data
                    val fullName = "${data.firstname} ${data.lastName}"
                    Response.Success(UserModel(name = fullName))
                }
                is Response.Loading -> response
                is Response.Error -> response
            }
        }
    }
}