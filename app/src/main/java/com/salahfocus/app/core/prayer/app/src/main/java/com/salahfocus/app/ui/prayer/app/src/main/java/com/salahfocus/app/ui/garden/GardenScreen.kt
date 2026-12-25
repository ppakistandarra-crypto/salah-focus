package com.salahfocus.app.ui.garden

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GardenScreen(prayerCount: Int) {
    val stageText = when {
        prayerCount == 0 -> "بذرة جديدة... حافظ على صلاتك لتبدأ في النمو."
        prayerCount in 1..5 -> "نبتة صغيرة بدأت تظهر."
        prayerCount in 6..15 -> "شجرة بدأت تقوى وتزدهر."
        else -> "حديقة مزدهرة ومباركة بإذن الله."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "حديقتك الإيمانية",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "عدد الصلوات المسجلة: $prayerCount",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stageText,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
