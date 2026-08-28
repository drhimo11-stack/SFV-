package com.shield.app.ui
import android.content.Context
import androidx.compose.runtime.*
import androidx.fragment.app.FragmentActivity
import androidx.compose.material3.*
import com.shield.app.ui.screens.*
@Composable fun ShieldRoot(vm:MainViewModel,a:FragmentActivity){val screen=vm.screen.collectAsState().value;when(screen){Screen.WELCOME->WelcomeScreen{vm.go(Screen.PIN_SETUP)};Screen.PIN_SETUP->PinSetupScreen(vm);Screen.PIN_VERIFY->PinVerifyScreen(vm);Screen.HOME->HomeScreen(vm);Screen.LOCK->LockSetupScreen(vm);Screen.FOCUS->FocusModeScreen(vm);Screen.BLOCKLIST->BlocklistScreen(vm);Screen.WHITELIST->WhitelistScreen(vm);Screen.STATS->StatsScreen(vm);Screen.SETTINGS->SettingsScreen(vm,a)}}
