@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.dangerdetector.presentation

import android.Manifest
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF6F7FB)
                ) {
                    AppNav()
                }
            }
        }
    }
}

@Composable
fun AppNav() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "main"
    ) {
        composable("main") {
            MainScreen(
                onHistory = { nav.navigate("history") }
            )
        }

        composable("history") {
            HistoryScreen(
                onBack = { nav.popBackStack() },
                onDetails = { id -> nav.navigate("details/$id") }
            )
        }

        composable(
            route = "details/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0

            DetailScreen(
                id = id,
                onBack = { nav.popBackStack() }
            )
        }
    }
}

@Composable
fun MainScreen(
    onHistory: () -> Unit,
    vm: ImageAnalysisViewModel = viewModel()
) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current

    val cameraUri = remember { mutableStateOf<Uri?>(null) }

    val pick = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { vm.updateSelectedImage(it) }
    }

    val camera = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { ok: Boolean ->
        if (ok) {
            cameraUri.value?.let { vm.updateSelectedImage(it) }
        }
    }

    val permission = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted: Boolean ->
        if (granted) {
            cameraUri.value?.let { camera.launch(it) }
        }
    }

    Scaffold(
        containerColor = Color(0xFFF6F7FB),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "DangerDetector",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                HeaderCard()
            }

            item {
                ImagePreviewCard(
                    bitmapAvailable = state.bitmap != null,
                    content = {
                        state.bitmap?.let { bitmap ->
                            Image(
                                bitmap = bitmap.asImageBitmap(),
                                contentDescription = "Обране зображення",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } ?: Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Зображення не обрано",
                                color = Color(0xFF6B7280)
                            )
                        }
                    }
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { pick.launch("image/*") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Галерея")
                    }

                    Button(
                        onClick = {
                            val file = File(
                                context.cacheDir,
                                "photo_${System.currentTimeMillis()}.jpg"
                            )

                            val uri = FileProvider.getUriForFile(
                                context,
                                "${context.packageName}.fileprovider",
                                file
                            )

                            cameraUri.value = uri
                            permission.launch(Manifest.permission.CAMERA)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Камера")
                    }
                }
            }

            item {
                Button(
                    enabled = !state.isLoading,
                    onClick = { vm.analyzeImage() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Виконується аналіз...")
                    } else {
                        Text("Виконати аналіз")
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onHistory,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Історія аналізів")
                }
            }

            state.error?.let { error ->
                item {
                    MessageCard(
                        text = error,
                        background = Color(0xFFFFEBEE),
                        textColor = Color(0xFFD32F2F)
                    )
                }
            }

            state.result?.let { result ->
                item {
                    ResultCard(
                        label = result.resultLabel,
                        confidence = result.confidence,
                        warning = state.warningMessage,
                        onSave = { vm.saveResult() }
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0F172A)
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = "Аналіз зображення",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Оберіть фото з галереї або зробіть знімок камерою для локального аналізу TensorFlow Lite.",
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
fun ImagePreviewCard(
    bitmapAvailable: Boolean,
    content: @Composable BoxScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(270.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (bitmapAvailable) Color.White else Color(0xFFE5E7EB)
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
            content = content
        )
    }
}

@Composable
fun ResultCard(
    label: String,
    confidence: Float,
    warning: String?,
    onSave: () -> Unit
) {
    val isDanger = label == "Небезпечно"
    val statusColor = if (isDanger) Color(0xFFD32F2F) else Color(0xFF2E7D32)
    val background = if (isDanger) Color(0xFFFFEBEE) else Color(0xFFE8F5E9)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Результат аналізу",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(background, RoundedCornerShape(14.dp))
                    .padding(14.dp)
            ) {
                Column {
                    Text(
                        text = label.uppercase(),
                        color = statusColor,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Ймовірність: ${"%.2f".format(confidence * 100)}%",
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { confidence.coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth(),
                        color = statusColor,
                        trackColor = Color(0xFFE5E7EB)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isDanger)
                    "Рекомендовані дії: не наближатися до об’єкта, не торкатися його та повідомити відповідальні служби."
                else
                    "Рекомендовані дії: ознак небезпеки не виявлено, однак результат є попередньою оцінкою моделі.",
                color = Color(0xFF374151)
            )

            warning?.let {
                Spacer(modifier = Modifier.height(10.dp))
                MessageCard(
                    text = it,
                    background = Color(0xFFFFF3E0),
                    textColor = Color(0xFFE65100)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Зберегти результат")
            }
        }
    }
}

@Composable
fun MessageCard(
    text: String,
    background: Color,
    textColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = background
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(12.dp),
            color = textColor,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun HistoryScreen(
    onBack: () -> Unit,
    onDetails: (Int) -> Unit,
    vm: HistoryViewModel = viewModel()
) {
    val state by vm.state.collectAsState()

    Scaffold(
        containerColor = Color(0xFFF6F7FB),
        topBar = {
            TopAppBar(
                title = { Text("Історія аналізів") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Назад")
                    }
                }
            )
        }
    ) { pad ->
        if (state.isEmpty) {
            Box(
                modifier = Modifier
                    .padding(pad)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Історія порожня")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(pad)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.items) { item ->
                    val isDanger = item.resultLabel == "Небезпечно"
                    val statusColor = if (isDanger) Color(0xFFD32F2F) else Color(0xFF2E7D32)
                    val background = if (isDanger) Color(0xFFFFEBEE) else Color(0xFFE8F5E9)

                    Card(
                        onClick = { onDetails(item.id) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(background, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = item.resultLabel,
                                    color = statusColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Ймовірність: ${"%.2f".format(item.confidence * 100)}%",
                                fontWeight = FontWeight.Medium
                            )

                            Text(
                                text = SimpleDateFormat(
                                    "dd.MM.yyyy HH:mm",
                                    Locale.getDefault()
                                ).format(Date(item.createdAt)),
                                color = Color(0xFF6B7280)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextButton(onClick = { onDetails(item.id) }) {
                                    Text("Деталі")
                                }

                                TextButton(onClick = { vm.deleteItem(item.id) }) {
                                    Text(
                                        text = "Видалити",
                                        color = Color(0xFFD32F2F)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


