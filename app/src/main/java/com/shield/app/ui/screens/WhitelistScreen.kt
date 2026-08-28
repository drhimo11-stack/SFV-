package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
@Composable fun WhitelistScreen(vm:MainViewModel){var p by remember{mutableStateOf("")};val list=vm.whites.collectAsState().value;Column(Modifier.fillMaxSize().padding(16.dp)){Text("Whitelist",style=MaterialTheme.typography.headlineSmall);Row{OutlinedTextField(p,{p=it},Modifier.weight(1f),label={Text("Regex pattern")});Button({vm.addWhite(p);p=""},Modifier.padding(start=6.dp)){Text("Add")}};LazyColumn{items(list){i->Row(Modifier.fillMaxWidth().padding(vertical=6.dp)){Text(i.pattern,Modifier.weight(1f));IconButton({vm.remove(i)}){Text("×")}}}};Text("Whitelist matches are checked before blocklist matches.");TextButton({vm.go(Screen.HOME)}){Text("Back")}}}
