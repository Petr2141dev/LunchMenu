package com.gusto.lunchmenu.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.gusto.lunchmenu.di.ServiceLocator
import com.gusto.lunchmenu.ui.theme.MyApplicationTheme

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupComposeUI()
    }

    private fun setupComposeUI() {
        enableEdgeToEdge()

        val useCase = ServiceLocator.getFormattedLunchMenuUseCase
        val factory = LunchViewModelFactory(useCase)
        val viewModel = ViewModelProvider(this, factory)[LunchViewModel::class.java]

        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LunchScreenContainer(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}