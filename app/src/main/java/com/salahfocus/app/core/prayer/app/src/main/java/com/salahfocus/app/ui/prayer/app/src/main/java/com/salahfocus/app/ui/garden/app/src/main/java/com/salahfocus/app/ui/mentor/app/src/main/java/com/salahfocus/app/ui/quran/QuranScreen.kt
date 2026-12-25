package com.salahfocus.app.ui.quran

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Surah(val id: Int, val name: String, val verses: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranScreen() {
    val surahs = remember {
        listOf(
            Surah(1, "الفاتحة", "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ (1) الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ (2) الرَّحْمَٰنِ الرَّحِيمِ (3) مَالِكِ يَوْمِ الدِّينِ (4) إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ (5) اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ (6) صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ (7)"),
            Surah(112, "الإخلاص", "قُلْ هُوَ اللَّهُ أَحَدٌ (1) اللَّهُ الصَّمَدُ (2) لَمْ يَلِدْ وَلَمْ يُولَدْ (3) وَلَمْ يَكُنْ لَهُ كُفُوًا أَحَدٌ (4)")
        )
    }

    var selectedSurah by remember { mutableStateOf<Surah?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = selectedSurah?.name ?: "القرآن الكريم") }
            )
        }
    ) { innerPadding ->
        if (selectedSurah == null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(surahs) { surah ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { selectedSurah = surah }
                    ) {
                        Text(
                            text = "سورة ${surah.name}",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Button(onClick = { selectedSurah = null }) {
                    Text(text = "العودة للقائمة")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = selectedSurah!!.verses,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        lineHeight = 36.sp,
                        textAlign = TextAlign.Right
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
