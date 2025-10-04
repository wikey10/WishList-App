package com.app.wishlistapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.app.wishlistapp.data.Wish
import kotlinx.coroutines.launch

@Composable
fun EditScreenView(
    id:Long,
    navController: NavController,
    wishViewModel: WishViewModel = viewModel()
    ){

    val snackMsg = remember {
        mutableStateOf("")
    }

    val scope = rememberCoroutineScope()

    val scaffoldState = remember { SnackbarHostState() }

    if(id!=0L) {
        val wish = wishViewModel.getWishByID(id).collectAsState(initial = Wish(id=0L, title = "", description = ""))
      wishViewModel.wishTitleState = wish.value.title
      wishViewModel.wishDescriptionState = wish.value.description
    }
    else{
        wishViewModel.wishTitleState =""
        wishViewModel.wishDescriptionState = ""
    }
    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = scaffoldState)
        },
        topBar = {
            AppBarView(
                onBackNavClicked = {
                    navController.navigateUp()
                },
                title = if(id!=0L)  stringResource(R.string.update_wish) else stringResource(R.string.add_wish),

            )
        },
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues = it).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
            ) {
            Spacer(modifier = Modifier.height(10.dp))
            WishTextField(
                label = "Title",
                value = wishViewModel.wishTitleState,
                onValueChanged = {
                    wishViewModel.onWishTitleChanged(it)
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            WishTextField(
                label = "Description",
                value = wishViewModel.wishDescriptionState,
                onValueChanged = {
                    wishViewModel.onWishDescriptionChanged(it)
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Magenta
                ),
                onClick = {
                if(wishViewModel.wishTitleState.isNotEmpty() && wishViewModel.wishDescriptionState.isNotEmpty()){
                    if(id!=0L){
                        wishViewModel.updateWish(Wish(
                            id = id,
                            title = wishViewModel.wishTitleState.trim(),
                            description = wishViewModel.wishDescriptionState.trim()

                        ))
                        snackMsg.value="Wish has been Updated"
                    }
                    else{
                        wishViewModel.addWish(Wish(
                            title = wishViewModel.wishTitleState.trim(),
                            description = wishViewModel.wishDescriptionState.trim()

                        ))
                        snackMsg.value="Wish has been created"
                    }
                }
                else{
                    snackMsg.value = "Enter field values to create a Wish"
                }
                    scope.launch {
                        scaffoldState.showSnackbar(snackMsg.value)
                        navController.navigateUp()
                    }
            }) {
                if(id==0L){
                    Text("Add Wish")
                }
                else Text("Update Wish")
            }
        }
    }
}

@Composable
fun WishTextField(
    label:String,
    value:String,
    onValueChanged : (String) ->Unit
){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChanged,
        label = {
            Text(label, color = Color.Black)
        },
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
    )
}

@Preview
@Composable
fun WishTextFieldPreview(){
    WishTextField(
        value = "text",
        label = "text",
        onValueChanged = {}
    )
}