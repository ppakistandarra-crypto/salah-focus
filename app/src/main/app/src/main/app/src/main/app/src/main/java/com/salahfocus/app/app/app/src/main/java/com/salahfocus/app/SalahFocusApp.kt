package com.salahfocus.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.salahfocus.app.ui.garden.GardenScreen
import com.salahfocus.app.ui.mentor.MentorScreen
import com.salahfocus.app.ui.prayer.PrayerVerificationScreen
import com.salahfocus.app.ui.quran.QuranScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalahFocusApp() {
    var selectedTab by remember { mutableStateOf(0) }
    var showPrayerVerification by remember { mutableStateOf(false) }

    if (showPrayerVerification) {
        PrayerVerificationScreen(
            onVerificationSuccess = { showPrayerVerification = false }
        )
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(text = "SalahFocus")
                    },
                    actions = {
                        Text(
                            text = "من تطوير معاذ هاني",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        label = { Text("الرئيسية") },
                        icon = { Icon(Icons.Default.Home, contentDescription = null) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        label = { Text("الحديقة") },
                        icon = { Icon(Icons.Default.Park, contentDescription = null) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        label = { Text("القرآن") },
                        icon = { Icon(Icons.Default.MenuBook, contentDescription = null) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        label = { Text("المرشد") },
                        icon = { Icon(Icons.Default.Person, contentDescription = null) }
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (selectedTab) {
                    0 -> Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                        Text(
                            text = "أهلاً بك يا معاذ",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { showPrayerVerification = true }) {
                            Text("تجربة شاشة قفل الصلاة")
                        }
                    }
                    1 -> GardenScreen(prayerCount = 5)
                    2 -> QuranScreen()
                    3 -> MentorScreen()
                }
            }
        }
    }
}
