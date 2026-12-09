package com.nagarro.cleanarch.presentation.login

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.nagarro.cleanarch.R
import com.nagarro.cleanarch.presentation.login.uistates.LoginUiState
import com.nagarro.cleanarch.databinding.ActivityMainBinding
import com.nagarro.cleanarch.presentation.common.hideLoading
import com.nagarro.cleanarch.presentation.common.showLoading
import com.nagarro.cleanarch.presentation.login.event.LoginEvent
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModels()

    private lateinit var viewBinding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewBinding = ActivityMainBinding.inflate(layoutInflater)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupObservers()
        setupUi()
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiStateFlow.collect { uiState ->
                    when (uiState) {
                        is LoginUiState.UserDataUiState -> handleSuccessfulLoading(uiState)

                        is LoginUiState.LoadingState -> handleLoadingState(uiState)
                        LoginUiState.ErrorUiState -> handleErrorState(uiState)
                    }
                }
            }
        }
    }

    private fun setupUi() {
        viewBinding.btnLogin.setOnClickListener { viewModel.onLoginClicked(LoginEvent.OnLoginClicked(
            viewBinding.etEmail.text.toString(),
            viewBinding.etPassword.text.toString()
        )) }
    }

    private fun handleLoadingState(uiState: LoginUiState.LoadingState) {
        if (uiState.showLoading) {
            showLoading()
        } else {
            hideLoading()
        }
    }

    private fun handleSuccessfulLoading(uiState: LoginUiState.UserDataUiState) {
        clearForm()
        Toast.makeText(this, "Login Successful for user {${uiState.model.name}}", Toast.LENGTH_SHORT).show()
    }

    private fun handleErrorState(uiState: LoginUiState) {
        clearForm()
        Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show()
    }

    private fun clearForm(){
        with(viewBinding){
            etEmail.setText("")
            etPassword.setText("")
        }
    }
}