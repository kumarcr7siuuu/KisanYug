package com.example.sih

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sih.ui.theme.SIHTheme
import com.example.sih.ui.theme.chatScreen.ChatScreen
import com.example.sih.ui.theme.dashBoard.FarmingAppScreen
import com.example.sih.ui.theme.dashBoard.RetailerAppScreen
import com.example.sih.ui.theme.discriptionScreenForRetailer.CropDescriptionScreen
import com.example.sih.ui.theme.landing.LoginScreen
import com.example.sih.ui.theme.landing.MobileVerificationScreen
import com.example.sih.ui.theme.landing.UserDetailsScreen
import com.example.sih.ui.theme.language.LanguageScreen
import com.example.sih.ui.theme.produceScreen.AddCropScreen
import com.example.sih.ui.theme.produceScreen.Crop
import com.example.sih.ui.theme.produceScreen.ProduceApp
import com.example.sih.ui.theme.produceScreen.ProduceListScreen
//import com.example.sih.ui.theme.landing.OtpVerificationScreen
import com.example.sih.ui.theme.selectorScreen.RoleSelectorScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SIHTheme {
                    MyApp()
                }
            }
        }
    }

@Composable
fun MyApp() {
    val navController = rememberNavController()
    var crops by remember {
        mutableStateOf(
            listOf(
                Crop(name = "Wheat", listedDaysAgo = 13),
                Crop(name = "Cauliflower", listedDaysAgo = 10),
                Crop(name = "Tomato", listedDaysAgo = 20),
                Crop(name = "Bhindi", listedDaysAgo = 18)
            )
        )
    }
    NavHost(
        navController = navController,
        startDestination = "language"
    ) {
        composable("language") { LanguageScreen(navController) }
        composable("selector") { RoleSelectorScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("otp/{phone}") { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone").orEmpty()
            MobileVerificationScreen(navController, phone)
        }
        composable("detail") { UserDetailsScreen(navController) }
        composable("dash") { backStackEntry ->
            val nameArg = navController.previousBackStackEntry?.savedStateHandle?.get<String>("user_name").orEmpty()
            FarmingAppScreen(navController, nameArg, crops)
        }
        composable("Retailerdash") { backStackEntry ->
            val nameArg = navController.previousBackStackEntry?.savedStateHandle?.get<String>("user_name").orEmpty()
            RetailerAppScreen(navController, nameArg, crops)
        }
        composable("chat"){ ChatScreen(navController) }
        composable(route = "produce") {
            ProduceListScreen(navController, crops)
        }
        composable("discription"){
            CropDescriptionScreen(navController)
        }
        composable(route = "register_crop") {
            AddCropScreen(
                navController = navController,
                onCropAdded = { newCrop ->
                    crops = crops + newCrop
                }
            )
        }
    }
}