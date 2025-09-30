package com.app.wishlistapp

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Navigation(
    viewModel: PaddingValues = viewModel(),
    navController: NavHostController= rememberNavController(),
    paddingValues: PaddingValues= PaddingValues()
               ){
   NavHost(
      navController = navController,
       startDestination = Screen.HomeScreen.route
   ){
       composable(Screen.HomeScreen.route){
           HomeView(paddingValues,
               navController = navController
               )
       }
       composable(Screen.AddScreen.route){
           EditScreenView(
               id = 0L,
               navController = navController
           )
       }
   }
}