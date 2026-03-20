package com.swiftnote.app.screenUI

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.swiftnote.app.R
import com.swiftnote.app.data.Note
import com.swiftnote.app.reminder.scheduleReminder
import com.swiftnote.app.viewModel.NoteViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


@SuppressLint("ScheduleExactAlarm")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteScreenUI(
    navController: NavHostController,
    noteId: Int = -1,
    noteTitle: String = "",
    noteContent: String = "",
    noteTimestamp: Long = System.currentTimeMillis(),
    reminderTime: Long = -1L
) {

    val viewModel: NoteViewModel = viewModel()

    var title by remember { mutableStateOf(noteTitle) }
    var content by remember { mutableStateOf(noteContent) }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf<Long?>(null) }
    var selectedTime by remember { mutableStateOf(if(reminderTime != -1L) reminderTime else null) }

    if(showDatePicker){
        DatePickerModal(
            onDateSelected = { date ->
                selectedDate = date
                showDatePicker = false
                showTimePicker = true
            },
            onDismiss = {
                showDatePicker = false
            }
        )
    }
    if(showTimePicker){
        DialWithDialogExample(
            onConfirm = { timePickerState ->
                val calendar = Calendar.getInstance()
                calendar.timeInMillis = selectedDate ?: System.currentTimeMillis()
                calendar.set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                calendar.set(Calendar.MINUTE, timePickerState.minute)
                calendar.set(Calendar.SECOND, 0)
                calendar.set(Calendar.MILLISECOND, 0)
                selectedTime = calendar.timeInMillis
                showTimePicker = false

            },
            onDismiss = {
                showTimePicker = false
            }

        )
    }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 10.dp, top = 40.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()

        ) {
            Image(
                painter = painterResource(id = R.drawable.outline_arrow_back_24),
                contentDescription = "Logo",
                modifier = Modifier
                    .clickable {
                        if(title.isNotEmpty() && content.isNotEmpty()){
                            if(noteId == -1){
                                viewModel.insertNote(Note(title = title, content = content, timestamp = noteTimestamp, reminderTime = selectedTime))
                            }
                            else{
                                viewModel.updateNote(Note(id = noteId, title = title, content = content, timestamp = noteTimestamp, reminderTime = selectedTime))
                            }
                        }

                        if(selectedTime != null){
                            scheduleReminder(navController.context, selectedTime ?: 0, title, content)
                        }


                        navController.popBackStack()
                    }
            )
            Spacer(modifier = Modifier.width(250.dp))
            Image(
                painter = painterResource(id = R.drawable.outline_circle_notifications_24),
                contentDescription = "Bin",
                modifier = Modifier
                    .clickable {
                        showDatePicker = true
                    }

                )
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(id = R.drawable.outline_delete_24),
                contentDescription = "Bin",
                modifier = Modifier
                    .clickable {
                        if(noteId != -1){
                            viewModel.deleteNote(Note(id = noteId, title = noteTitle, content = noteContent, timestamp = noteTimestamp))
                        }
                        navController.popBackStack()
                    }

            )

        }

        Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                },
                label = { Text(text = "Title") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 10.dp)
            )
        Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = content,
                onValueChange = {
                    content = it
                },
                label = { Text(text = "Note") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .padding(end = 10.dp)
            )
        Spacer(modifier = Modifier.height(16.dp))

        val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val timeFormatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        val formattedDate = dateFormatter.format(selectedDate ?: selectedTime?: Date())
        val formattedTime = timeFormatter.format(selectedTime?: Date())

        if(selectedTime != null){
            Text(
                text = "Reminder: $formattedDate at $formattedTime"
            )
        }
        else{
            Text(
                text = "Reminder: No reminder set"
            )
        }

    }
    
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerModal(
    onDateSelected: (Long?) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState()

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onDateSelected(datePickerState.selectedDateMillis)
                onDismiss()
            }) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialWithDialogExample(
    onConfirm: (TimePickerState) -> Unit,
    onDismiss: () -> Unit,
) {
    val currentTime = Calendar.getInstance()

    val timePickerState = rememberTimePickerState(
        initialHour = currentTime.get(Calendar.HOUR_OF_DAY),
        initialMinute = currentTime.get(Calendar.MINUTE),
        is24Hour = true,
    )

    TimePickerDialog(
        onDismiss = { onDismiss() },
        onConfirm = { onConfirm(timePickerState) }
    ) {
        TimePicker(
            state = timePickerState,
        )
    }
}

@Composable
fun TimePickerDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    content: @Composable () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        dismissButton = {
            TextButton(onClick = { onDismiss() }) {
                Text("Dismiss")
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm() }) {
                Text("OK")
            }
        },
        text = { content() }
    )
}