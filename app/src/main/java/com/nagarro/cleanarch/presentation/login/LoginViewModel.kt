package com.nagarro.cleanarch.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nagarro.cleanarch.presentation.login.uistates.LoginUiState
import com.nagarro.cleanarch.data.network.Response
import com.nagarro.cleanarch.presentation.login.event.LoginEvent
import com.nagarro.cleanarch.domain.usecase.UserDetailsUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class LoginViewModel : ViewModel() {

    private val _uiStateFlow: MutableStateFlow<LoginUiState> =
        MutableStateFlow(LoginUiState.LoadingState(false))
    val uiStateFlow: StateFlow<LoginUiState> = _uiStateFlow

    fun onLoginClicked(onLoginClicked: LoginEvent.OnLoginClicked) {
        UserDetailsUsecase().getUserDetails(onLoginClicked)
            .onEach { response ->
                when (response) {
                    is Response.Loading -> {
                        _uiStateFlow.value = LoginUiState.LoadingState(response.isLoading)
                    }
                    is Response.Success -> {
                        _uiStateFlow.value = LoginUiState.UserDataUiState(response.data)
                    }
                    is Response.Error -> {
                        _uiStateFlow.value = LoginUiState.ErrorUiState
                    }
                }
            }
            .launchIn(viewModelScope)
    }
}