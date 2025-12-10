package com.example.thedisneygallery.commun.features.presentation.view

import android.graphics.drawable.Icon
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory


@Composable
fun ActionList() {
    FavouriteMulti()
    ExportToJSON()
}

@Composable
fun ExportToJSON() {
   Button(onClick = {
//        val moshiBuilder = Moshi.Builder()
//            .add(KotlinJsonAdapterFactory())
//            .build()
//        val jsonAdapter = moshiBuilder.adapter(DisneyCharacter::class.java)
//        jsonAdapter.toJson(character)
          }) {
        Text(text = "Export to JSON")
    }
}

@Composable
fun FavouriteMulti() {
}

@Composable
fun SelectMultiple(){
    FloatingActionButton(onClick = {/*TODO*/},modifier = Modifier.offset(x = (-16).dp, y = (-24).dp)) {
        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Select")
    }
    ActionList()
}
@Composable
fun ButtonList() {
    favouriteBtn()
    CopyandPaste()
    CharacterDetailScreen()
    DeleteCharacter()
    ExportToJSON()
}

@Composable
fun favouriteBtn() {
    var clicked by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.tertiary)
    ) {
        Button(onClick = { clicked = !clicked }) {
            Text(text = if (clicked) " Unfavourite" else "Favourite")
            Log.d("clicked it works ?", clicked.toString())
        }

    }
}

@Composable
fun CopyandPaste() {
    Button(onClick = { /*TODO*/ }){
        Text(text = "Copy and Paste")
    }
}

@Composable
fun CharacterDetailScreen() {
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Character Detail Screen")
    }
}

@Composable
fun DeleteCharacter() {
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Delete ")
    }
}
// Sorting composable
@Composable
fun sortCharacters(){
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Sort Characters")
    }
}
// intents composables
/*
* Share with Friends through messages
 */
@Composable
fun shareWithFriends(){
    Button(onClick = {}) {
        Text(text = "Share with Friends")
    }
}
/* Search in Browser
* */
@Composable
fun moreInformation(){
    Button(onClick = { /*TODO*/ }) {
        Text(text = "More Information")
    }

}