package com.nagarro.cleanarch.presentation.login.uistates

import com.nagarro.cleanarch.presentation.login.uidata.UserModel

sealed class LoginUiState {
    object ErrorUiState : LoginUiState()
    class UserDataUiState(val model: UserModel): LoginUiState()
    class LoadingState(val showLoading: Boolean): LoginUiState()
}