package com.shield.app.ui.screens
import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shield.app.ui.*
@Composable fun HomeScreen(vm:MainViewModel){val today=vm.today.collectAsState().value;val active=vm.lock.active();Column(Modifier.fillMaxSize().padding(16.dp)){Text("Shield",style=MaterialTheme.typography.displayLarge);Spacer(Modifier.height(12.dp));Card(Modifier.fillMaxWidth()){Column(Modifier.padding(16.dp)){Text("Protection status");Text(if(isAccessibilityEnabled())"You are protected" else "Protection is off",color=if(isAccessibilityEnabled())MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)}};Spacer(Modifier.height(10.dp));Card(Modifier.fillMaxWidth()){Text("Blocked today: $today",Modifier.padding(16.dp))};if(active){Card(Modifier.fillMaxWidth().padding(top=10.dp)){Text("Lock active — ${vm.lock.remainingText()}",Modifier.padding(16.dp))}};Spacer(Modifier.height(12.dp));val items=listOf("Lock for N days" to Screen.LOCK,"Focus mode" to Screen.FOCUS,"Blocklist" to Screen.BLOCKLIST,"Whitelist" to Screen.WHITELIST,"Stats" to Screen.STATS,"Settings" to Screen.PIN_VERIFY);items.chunked(2).forEach{Row(Modifier.fillMaxWidth()){it.forEach{(t,s)->Button({vm.go(s)},Modifier.weight(1f).padding(4.dp)){Text(t)}}}};Spacer(Modifier.height(10.dp));Text("Setup checklist",style=MaterialTheme.typography.titleMedium);Text("Accessibility  ${if(isAccessibilityEnabled())"✓" else "!"}");Text("Device Admin  ${if(isAdminEnabled())"✓" else "!"}");Text("PIN  ${if(vm.pin.hasPin())"✓" else "!"}")}}
@Composable private fun isAccessibilityEnabled():Boolean{val enabled=Settings.Secure.getString(androidx.compose.ui.platform.LocalContext.current.contentResolver,Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES)?:"";return enabled.contains("com.shield.app",true)}
@Composable private fun isAdminEnabled():Boolean{val c=androidx.compose.ui.platform.LocalContext.current;val d=c.getSystemService(android.app.admin.DevicePolicyManager::class.java);return d.isAdminActive(android.content.ComponentName(c,com.shield.app.admin.ShieldDeviceAdminReceiver::class.java))}
