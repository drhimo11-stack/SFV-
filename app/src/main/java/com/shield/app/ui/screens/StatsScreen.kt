package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
@Composable fun StatsScreen(vm:MainViewModel){val t=vm.today.collectAsState().value;val w=vm.week.collectAsState().value;val total=vm.total.collectAsState().value;val top=vm.top.collectAsState().value;Column(Modifier.fillMaxSize().padding(16.dp)){Text("Statistics",style=MaterialTheme.typography.headlineSmall);Row(Modifier.fillMaxWidth()){listOf("Today" to t,"Week" to w,"Total" to total).forEach{(n,v)->Card(Modifier.weight(1f).padding(4.dp)){Column(Modifier.padding(12.dp)){Text(n);Text(v.toString(),style=MaterialTheme.typography.headlineSmall)}}}};Text("Top 10 hosts",style=MaterialTheme.typography.titleMedium);LazyColumn{items(top){Text("${it.host} — ${it.count}",Modifier.padding(6.dp))}};TextButton({vm.go(Screen.HOME)}){Text("Back")}}}
