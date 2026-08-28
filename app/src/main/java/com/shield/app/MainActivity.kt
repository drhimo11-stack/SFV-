package com.shield.app

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.compose.setContent
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shield.app.admin.ShieldDeviceAdminReceiver
import com.shield.app.ui.MainViewModel
import com.shield.app.ui.ShieldRoot
import com.shield.app.ui.theme.ShieldTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ShieldTheme { val vm: MainViewModel = viewModel(); ShieldRoot(vm, this) } }
    }
    fun openAccessibility() { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
    fun openAdmin() { startActivity(Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN).putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, ComponentName(this, ShieldDeviceAdminReceiver::class.java))) }
}
