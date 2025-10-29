package com.example.talko.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.talko.util.getUsername

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    var username by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        getUsername { fetchedName ->
            username = fetchedName ?: "Unknown"
        }
    }

    Column(modifier = modifier.padding(8.dp)) {
        Text(text = "User: ${username ?: "Loading..."}")
    }
}
