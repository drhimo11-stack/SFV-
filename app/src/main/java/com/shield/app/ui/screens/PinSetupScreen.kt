package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.MainViewModel
@Composable fun PinSetupScreen(vm:MainViewModel){var p by remember{mutableStateOf("")};var c by remember{mutableStateOf("")};Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.Center){Text("Set your PIN",style=MaterialTheme.typography.headlineSmall);Spacer(Modifier.height(16.dp));OutlinedTextField(p,{p=it.filter(Char::isDigit).take(8)},label={Text("PIN")});OutlinedTextField(c,{c=it.filter(Char::isDigit).take(8)},label={Text("Confirm PIN")},modifier=Modifier.padding(top=8.dp));Spacer(Modifier.height(16.dp));Button(onClick={vm.setPin(p)},enabled=p.length in 4..8&&p==c,modifier=Modifier.fillMaxWidth()){Text("Save PIN")}}}
