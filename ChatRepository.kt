package com.chronos.rpg

import com.google.gson.Gson
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

data class ChatRequest(val message: String, val worldId: String = "demo-world", val sessionId: String = "demo-session")
data class ChatResponse(val reply: String)

class ChatRepository {
    companion object {
        // Android Emulator -> host computer. For a physical phone, use your computer's LAN IP.
        private const val BASE_URL = "http://10.0.2.2:8000"
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(90, TimeUnit.SECONDS)
        .build()
    private val gson = Gson()

    suspend fun send(message: String): String {
        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val payload = gson.toJson(ChatRequest(message))
            val body = payload.toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url("$BASE_URL/chat")
                .post(body)
                .build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) error("Backend error: ${response.code}")
                val responseBody = response.body?.string() ?: error("Empty response")
                gson.fromJson(responseBody, ChatResponse::class.java).reply
            }
        }
    }
}
