package com.swiftnote.app.screenUI

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.toLong
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.swiftnote.app.navigation.NavigationRoutes
import com.swiftnote.app.viewModel.NoteViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun HomeScreenUI(navController: NavHostController) {
    val viewModel: NoteViewModel = viewModel()
    val notes by viewModel.allNotes.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 10.dp, top = 30.dp, end = 10.dp)
    ) {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = {
                    navController.navigate(NavigationRoutes.NoteScreen())
                }) {
                    Icon(Icons.Filled.Add, contentDescription = "Add")
                }

            }
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(it)
            ) {
                items(notes.size){ it ->
                    Box(
                        modifier = Modifier
                            .background(color = Color.White)
                            .clickable {
                                navController.navigate(NavigationRoutes.NoteScreen(
                                    notes[it].id,
                                    notes[it].title,
                                    notes[it].content,
                                    notes[it].timestamp,
                                    notes[it].reminderTime ?: -1L
                                ))

                            }
                    ) {
                        Column(

                        ) {
                            Text(
                                text = notes[it].title,
                                color = Color.Black,
                                fontSize = 20.sp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = notes[it].content,
                                color = Color.Black,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(notes[it].timestamp),
                                color = Color.Black
                                )
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))


                }


            }
        }

    }

    
}

