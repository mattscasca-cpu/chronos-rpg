package com.chronos.rpg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

data class ChatMessage(val text: String, val fromPlayer: Boolean)

class ChatViewModel : ViewModel() {
    private val repository = ChatRepository()
    var messages by mutableStateOf(
        listOf(ChatMessage("Benvenuto in CHRONOS. Il tuo mondo è pronto: raccontami chi sei e da dove comincia la tua storia.", false))
    )
        private set
    var input by mutableStateOf("")
    var loading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun send() {
        val text = input.trim()
        if (text.isEmpty() || loading) return
        messages = messages + ChatMessage(text, true)
        input = ""
        loading = true
        error = null
        viewModelScope.launch {
            try {
                val answer = repository.send(text)
                messages = messages + ChatMessage(answer, false)
            } catch (e: Exception) {
                error = "Non riesco a raggiungere il master. Controlla che il backend sia avviato."
                messages = messages + ChatMessage("Il master non è raggiungibile in questo momento. Riprova tra poco.", false)
            } finally {
                loading = false
            }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ChronosApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChronosApp(vm: ChatViewModel = viewModel()) {
    val ink = Color(0xFF171A20)
    val panel = Color(0xFF222731)
    val gold = Color(0xFFC9A66B)
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = gold,
            background = ink,
            surface = panel,
            onBackground = Color(0xFFF2EFE8),
            onSurface = Color(0xFFF2EFE8)
        )
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("CHRONOS", style = MaterialTheme.typography.titleLarge)
                            Text("IL TUO MONDO · NUOVA PARTITA", style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = {}) { Icon(Icons.Default.MenuBook, contentDescription = "Diario") }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = ink)
                )
            },
            containerColor = ink,
            bottomBar = {
                Surface(color = panel, tonalElevation = 4.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = vm.input,
                            onValueChange = { vm.input = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Cosa fai?") },
                            maxLines = 4,
                            shape = RoundedCornerShape(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        IconButton(onClick = vm::send, enabled = !vm.loading) {
                            Icon(Icons.Default.Send, contentDescription = "Invia", tint = gold)
                        }
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                Text(
                    "LA STORIA È TUA. LE SCELTE SONO TUE.",
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = gold
                )
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(vm.messages) { message ->
                        MessageBubble(message)
                    }
                    if (vm.loading) {
                        item { Text("Il master sta pensando…", color = gold, modifier = Modifier.padding(8.dp)) }
                    }
                }
                vm.error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(12.dp))
                }
            }
        }
    }
}

@Composable
fun MessageBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.fromPlayer) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            color = if (message.fromPlayer) Color(0xFF344052) else Color(0xFF252B35),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.widthIn(max = 330.dp)
        ) {
            Column(Modifier.padding(14.dp)) {
                Text(
                    if (message.fromPlayer) "TU" else "MASTER",
                    color = Color(0xFFC9A66B),
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(Modifier.height(5.dp))
                Text(message.text, color = Color(0xFFF2EFE8), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
