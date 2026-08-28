package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
@Composable fun BlocklistScreen(vm:MainViewModel){var p by remember{mutableStateOf("")};val list=vm.blocks.collectAsState().value;Column(Modifier.fillMaxSize().padding(16.dp)){Text("Blocklist",style=MaterialTheme.typography.headlineSmall);Row{OutlinedTextField(p,{p=it},Modifier.weight(1f),label={Text("Regex pattern")});Button({vm.addBlock(p);p=""},Modifier.padding(start=6.dp)){Text("Add")}};LazyColumn{items(list){i->Row(Modifier.fillMaxWidth().padding(vertical=6.dp)){Text(i.pattern,Modifier.weight(1f));IconButton({vm.remove(i)}){Text("×")}}}};TextButton({vm.go(Screen.HOME)}){Text("Back")}}}
