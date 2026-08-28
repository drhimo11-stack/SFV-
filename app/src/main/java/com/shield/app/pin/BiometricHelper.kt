package com.shield.app.pin

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

object BiometricHelper { fun available(a:FragmentActivity)=BiometricManager.from(a).canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.BIOMETRIC_WEAK)==BiometricManager.BIOMETRIC_SUCCESS
fun prompt(a:FragmentActivity,onSuccess:()->Unit){val executor=ContextCompat.getMainExecutor(a);val p=BiometricPrompt(a,executor,object:BiometricPrompt.AuthenticationCallback(){override fun onAuthenticationSucceeded(r:BiometricPrompt.AuthenticationResult){onSuccess()}});p.authenticate(BiometricPrompt.PromptInfo.Builder().setTitle("Unlock Shield settings").setSubtitle("Confirm your identity").setNegativeButtonText("Use PIN").build())}}
