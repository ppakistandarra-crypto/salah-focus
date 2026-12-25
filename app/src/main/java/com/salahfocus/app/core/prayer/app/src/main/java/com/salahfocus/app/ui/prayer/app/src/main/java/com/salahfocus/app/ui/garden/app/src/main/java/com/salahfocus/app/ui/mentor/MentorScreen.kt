package com.salahfocus.app.ui.mentor

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MentorScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "المرشد الروحي",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "قال رسول الله ﷺ: (اتق الله حيثما كنت، وأتبع السيئة الحسنة تمحها، وخالق الناس بخلق حسن)."
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "تذكر يا معاذ أن الصلاة عماد الدين، وكل صلاة تحافظ عليها هي خطوة لقربك من الله وهدوء بالك."
        )
    }
}

