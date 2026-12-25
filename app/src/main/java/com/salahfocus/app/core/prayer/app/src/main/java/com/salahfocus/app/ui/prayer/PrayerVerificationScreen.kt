package com.salahfocus.app.ui.prayer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrayerVerificationScreen(
    onVerificationSuccess: () -> Unit
) {
    var isVerified by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "وقت الصلاة - التحقق من الوضوء",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "يرجى تصوير السجادة أو الحوض لفتح التطبيقات.")
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(onClick = {
            // محاكاة التحقق الناجح
            isVerified = true
            onVerificationSuccess()
        }) {
            Text(text = "تصوير والتحقق")
        }
    }
}
