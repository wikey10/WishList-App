package com.app.wishlistapp

import android.graphics.drawable.shapes.Shape
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.app.wishlistapp.data.DummyWish
import com.app.wishlistapp.data.Wish

@Composable
fun HomeView(innerPadding: PaddingValues= PaddingValues(),
             navController: NavHostController,
             wishViewModel: WishViewModel = viewModel()
             ){
    val context = LocalContext.current

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier.padding(all = 20.dp),
                contentColor = Color.White,
                containerColor = Color.Black,
                shape = CircleShape,
                onClick = {
                    navController.navigate(Screen.AddScreen.route)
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

        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(it)
        ){

            items(DummyWish.wishList){
                wish-> WishItem(wish = wish) { }
            }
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

