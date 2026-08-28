package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
@Composable fun PinVerifyScreen(vm:MainViewModel){var p by remember{mutableStateOf("")};var error by remember{mutableStateOf("")};Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.Center){Text("Enter PIN",style=MaterialTheme.typography.headlineSmall);OutlinedTextField(p,{p=it.filter(Char::isDigit).take(8)},label={Text("PIN")});if(error.isNotBlank())Text(error,color=MaterialTheme.colorScheme.error);Spacer(Modifier.height(12.dp));Button(onClick={if(vm.pin.verify(p))vm.go(Screen.SETTINGS)else error="Incorrect PIN. Attempts remaining: ${vm.pin.attemptsRemaining()}"},modifier=Modifier.fillMaxWidth()){Text("Unlock")}}}
