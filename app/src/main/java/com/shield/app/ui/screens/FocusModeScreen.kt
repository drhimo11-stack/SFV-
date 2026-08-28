package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
import androidx.datastore.preferences.core.*
@Composable fun FocusModeScreen(vm:MainViewModel){val s=vm.settingsState.collectAsState().value;var start by remember(s.focusStart){mutableStateOf(s.focusStart)};var end by remember(s.focusEnd){mutableStateOf(s.focusEnd)};Column(Modifier.fillMaxSize().padding(20.dp)){Text("Focus mode",style=MaterialTheme.typography.headlineSmall);Row{Text("Enabled");Switch(s.focusEnabled){v->vm.updateSettings{it[booleanPreferencesKey("focus")]=v}}};Text("Start: $start:00");Slider(start/23f,{v->start=(v*23).toInt();vm.updateSettings{it[intPreferencesKey("fs")]=start}});Text("End: $end:00");Slider(end/23f,{v->end=(v*23).toInt();vm.updateSettings{it[intPreferencesKey("fe")]=end}});Text("Allowed apps: calls and SMS");TextButton({vm.go(Screen.HOME)}){Text("Back")}}}
