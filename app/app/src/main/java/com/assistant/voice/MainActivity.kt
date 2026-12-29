package com.assistant.voice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.google.ai.client.generativeai.GenerativeModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // અહીં આપણે સિમ્પલ UI બનાવીશું
            var prompt by remember { mutableStateOf("") }
            var response by remember { mutableStateOf("Ready") }
            var isLoading by remember { mutableStateOf(false) }

            // TODO: અહીં તમારી API Key ઉમેરો
            val generativeModel = remember {
                GenerativeModel(
                    modelName = "gemini-pro",
                    apiKey = "AIzaSy..." // TODO: અહીં API Key મુકો
                )
            }

            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                TextField(
                    value = prompt,
                    onValueChange = { prompt = it },
                    label = { Text("Enter prompt") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        isLoading = true
                        kotlinx.coroutines.GlobalScope.launch {
                            try {
                                val result = generativeModel.generateContent(prompt)
                                response = result.text ?: "No response"
                            } catch (e: Exception) {
                                response = "Error: ${e.localizedMessage}"
                            } finally {
                                isLoading = false
                            }
                        }
                    },
                    enabled = !isLoading && prompt.isNotBlank()
                ) {
                    Text(if (isLoading) "Generating..." else "Ask Gemini")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = response)
            }
        }
    }
}
