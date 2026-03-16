package com.aulasandriod.navegacaofluxotela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aulasandriod.navegacaofluxotela.screens.LoginScreen
import com.aulasandriod.navegacaofluxotela.screens.MenuScreen
import com.aulasandriod.navegacaofluxotela.screens.PedidosScreen
import com.aulasandriod.navegacaofluxotela.screens.PerfilScreen
import com.aulasandriod.navegacaofluxotela.ui.theme.NavegacaoFluxoTelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacaoFluxoTelaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "login"
                    ) {
                        composable(route = "login") { LoginScreen() }
                        composable(route = "menu") { MenuScreen() }
                        composable(route = "perfil") { PerfilScreen() }
                        composable(route = "pedidos") { PedidosScreen() }
                    }
                }
            }
        }
    }
}
