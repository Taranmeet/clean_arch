package com.nagarro.cleanarch.presentation.login.event

sealed interface LoginEvent {
    class OnLoginClicked(val email: String?, val password: String?) : LoginEvent
}