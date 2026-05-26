package com.example.dangerdetector.presentation

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    id: Int,
    onBack: () -> Unit,
    vm: HistoryViewModel = viewModel()
) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current

    val item = state.items.firstOrNull { it.id == id }

    Scaffold(
        containerColor = Color(0xFFF6F7FB),
        topBar = {
            TopAppBar(
                title = { Text("Детальний перегляд") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Назад")
                    }
                }
            )
        }
    ) { pad ->
        if (item == null) {
            Box(
                modifier = Modifier
                    .padding(pad)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Запис не знайдено")
            }
            return@Scaffold
        }

        val isDanger = item.resultLabel == "Небезпечно"
        val statusColor = if (isDanger) Color(0xFFD32F2F) else Color(0xFF2E7D32)
        val background = if (isDanger) Color(0xFFFFEBEE) else Color(0xFFE8F5E9)

        Column(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val bitmap = remember(item.imagePath) {
                runCatching {
                    context.contentResolver
                        .openInputStream(Uri.parse(item.imagePath))
                        ?.use { BitmapFactory.decodeStream(it) }
                }.getOrNull()
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "Зображення результату",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Зображення недоступне")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(background, RoundedCornerShape(14.dp))
                            .padding(14.dp)
                            .fillMaxWidth()
                    ) {
                        Column {
                            Text(
                                text = item.resultLabel.uppercase(),
                                color = statusColor,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleLarge
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Ймовірність: ${"%.2f".format(item.confidence * 100)}%",
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            LinearProgressIndicator(
                                progress = { item.confidence.coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth(),
                                color = statusColor,
                                trackColor = Color(0xFFE5E7EB)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Дата та час обробки",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = SimpleDateFormat(
                            "dd.MM.yyyy HH:mm",
                            Locale.getDefault()
                        ).format(Date(item.createdAt)),
                        color = Color(0xFF374151)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Рекомендовані дії",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = if (isDanger)
                            "Не наближатися до об’єкта, не торкатися його та повідомити відповідальні служби. Результат є попередньою оцінкою моделі."
                        else
                            "Ознак небезпеки не виявлено. Результат є попередньою оцінкою моделі та не замінює професійну перевірку.",
                        color = Color(0xFF374151)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Назад")
                }

                Button(
                    onClick = {
                        vm.deleteItem(item.id)
                        onBack()
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD32F2F)
                    )
                ) {
                    Text("Видалити")
                }
            }
        }
    }
}