package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
@Composable fun LockSetupScreen(vm:MainViewModel){var d by remember{mutableStateOf("7")};Column(Modifier.fillMaxSize().padding(20.dp)){Text("Lock protection",style=MaterialTheme.typography.headlineSmall);Text("Active: ${vm.lock.active()} ${if(vm.lock.active())vm.lock.remainingText() else ""}");OutlinedTextField(d,{d=it.filter(Char::isDigit).take(3)},label={Text("Days (1–365)")});Row{listOf(1,3,7,30,90).forEach{Button({d=it.toString()},Modifier.padding(3.dp)){Text(it.toString())}}};Button({vm.startLock(d.toIntOrNull()?.coerceIn(1,365)?:7)},enabled=!vm.lock.active(),modifier=Modifier.fillMaxWidth()){Text("Start lock")};TextButton({vm.go(Screen.HOME)}){Text("Back")}}}
