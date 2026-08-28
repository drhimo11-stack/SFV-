package com.shield.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable fun WelcomeScreen(onStart:()->Unit){Column(Modifier.fillMaxSize().padding(28.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){Icon(Icons.Filled.Shield,null,Modifier.size(96.dp),tint=MaterialTheme.colorScheme.secondary);Text("Welcome to Shield",style=MaterialTheme.typography.displayLarge);Spacer(Modifier.height(16.dp));Text("Shield helps you protect your attention by blocking configured web and app content.",style=MaterialTheme.typography.bodyLarge);Spacer(Modifier.height(24.dp));Text("Setup steps: enable Accessibility, enable Device Admin, and create a PIN.");Spacer(Modifier.height(28.dp));Button(onClick=onStart,modifier=Modifier.fillMaxWidth()){Text("Start Setup")}}}
