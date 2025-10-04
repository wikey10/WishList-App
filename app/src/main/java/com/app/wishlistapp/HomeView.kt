package com.app.wishlistapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.app.wishlistapp.data.Wish

@Composable
fun HomeView(innerPadding: PaddingValues= PaddingValues(),
             navController: NavHostController,
             wishViewModel: WishViewModel = viewModel()
             ){
    val context = LocalContext.current
    val wishes by wishViewModel.getAllWishes.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier.padding(all = 20.dp),
                contentColor = Color.White,
                containerColor = Color.Black,
                shape = CircleShape,
                onClick = {
                    navController.navigate(Screen.AddScreen.route+"/0L")
//                    Toast.makeText(context,"Button Clicked",Toast.LENGTH_LONG).show()

                }) {
                Icon(imageVector = Icons.Default.Add,
                    contentDescription = null
                    )
            }
        },
        topBar = {
            AppBarView(
                title = "WishList",
                {
                }
            )
        }
    ) {

       if(wishes.isNotEmpty()){
           LazyColumn(modifier = Modifier
               .fillMaxSize()
               .padding(16.dp)
               .padding(it)
           ){

               items(wishes, key = {wish-> wish.id}){
                       wish->

                   val dismissState = rememberSwipeToDismissBoxState(
                       confirmValueChange = {
                           if(it == SwipeToDismissBoxValue.EndToStart){
                               wishViewModel.deleteWish(id = wish.id)
                               true
                           }
                           else{
                               false
                           }
                       }

                   )
                   SwipeToDismissBox(
                       state = dismissState,
                       backgroundContent = {
                           DeleteBackground(dismissState) // Red delete background
                       },
                       content = {
                           WishItem(wish = wish){
                               val id = wish.id
                               navController.navigate(Screen.AddScreen.route+ "/$id")
                           }
                       }
                   )

               }
           }
       }
        else{
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(it).padding(16.dp).fillMaxSize()) { Text("NO Records Found") }
        }
        }
    }



@Composable
fun WishItem(wish: Wish, onClick:()->Unit ){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp).clickable {
                onClick()
            },
        elevation = CardDefaults.cardElevation(
            10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(wish.title, fontWeight = FontWeight.ExtraBold)
            Text(wish.description, )
        }
    }
}

@Composable
fun DeleteBackground(dismissState: SwipeToDismissBoxState) {
    // Detect swipe direction
    val color = if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart) {
        Color.Red
    } else {
        Color.Transparent
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color)
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Icon(
            imageVector = Icons.Default.Delete,
            contentDescription = "Delete",
            tint = Color.White
        )
    }
}

