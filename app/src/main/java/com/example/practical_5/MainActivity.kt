package com.example.practical_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.practical_5.ui.MainViewModel
import com.example.practical_5.ui.theme.Practical5Theme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practical5Theme(darkTheme = viewModel.isDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = if (viewModel.isDarkTheme) Color.DarkGray else Color.White,
                    contentColor = if (viewModel.isDarkTheme) Color.White else Color.Black
                ) {
                    MainScreen(viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel) {
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Increase this spacer height to move buttons further down
        Spacer(modifier = Modifier.height(48.dp))

        // Horizontal row of buttons with rounded corners
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { selectedTab = 0 },
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Part 1")
            }

            Button(
                onClick = { selectedTab = 1 },
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Part 2")
            }

            Button(
                onClick = { selectedTab = 2 },
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Part 3")
            }

            Button(
                onClick = { selectedTab = 3 },
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Part 4")
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Content area
        when (selectedTab) {
            0 -> Part1Screen(viewModel)
            1 -> Part2Screen(viewModel)
            2 -> Part3Screen(viewModel)
            3 -> Part4Screen(viewModel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Part1Screen(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Welcome message if name is saved
        if (viewModel.userName.isNotBlank()) {
            Text(
                text = "Welcome back, ${viewModel.userName}!",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }

        // Name input field
        OutlinedTextField(
            value = viewModel.userName,
            onValueChange = { viewModel.updateUserNameInput(it) },
            label = { Text("Your Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Save button
        Button(
            onClick = { viewModel.saveUserName(viewModel.userName) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Name")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Theme toggle
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (viewModel.isDarkTheme) "Dark Theme" else "Light Theme",
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = viewModel.isDarkTheme,
                onCheckedChange = { viewModel.toggleTheme() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Part2Screen(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Note input
        OutlinedTextField(
            value = viewModel.userNote,
            onValueChange = { viewModel.updateNoteInput(it) },
            label = { Text("Write your note") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Save and Read Note buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { viewModel.saveNote() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Save Note")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = { viewModel.loadSavedNote() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Read Note")
            }
        }

        // Display saved note
        if (viewModel.noteContent.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Saved Note:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = viewModel.noteContent,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .background(Color.LightGray.copy(alpha = 0.3f))
                    .padding(8.dp)
            )
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        // Cache message input
        OutlinedTextField(
            value = viewModel.cacheMessage,
            onValueChange = { viewModel.updateCacheMessageInput(it) },
            label = { Text("Write message for cache") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.saveCacheMessage() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save to Cache")
        }

        // Display cached content if exists
        if (viewModel.cachedContent.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Cached Message:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = viewModel.cachedContent,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .background(Color.LightGray.copy(alpha = 0.3f))
                    .padding(8.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Part3Screen(viewModel: MainViewModel) {
    val colors by viewModel.allColors.observeAsState(emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Color input fields
        OutlinedTextField(
            value = viewModel.colorName,
            onValueChange = { viewModel.updateColorNameInput(it) },
            label = { Text("Color Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = viewModel.colorHex,
            onValueChange = { viewModel.updateColorHexInput(it) },
            label = { Text("Color Hex Value (e.g., #FF0000)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.saveColor() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Color")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Color delete field
        var colorToDelete by remember { mutableStateOf("") }

        OutlinedTextField(
            value = colorToDelete,
            onValueChange = { colorToDelete = it },
            label = { Text("Enter color name to delete") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (colorToDelete.isNotBlank()) {
                    viewModel.deleteColor(colorToDelete)
                    colorToDelete = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Color")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display saved colors
        Text(
            text = "Saved Colors:",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(colors) { color ->
                val colorValue = parseColorSafely(color.hexValue)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(colorValue)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${color.name} (${color.hexValue})",
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { viewModel.deleteColor(color.name) }) {
                        Text("X")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Part4Screen(viewModel: MainViewModel) {
    val colors by viewModel.allColors.observeAsState(emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Part 4: Room + SharedPreferences",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Auto-filled with last saved color name
        OutlinedTextField(
            value = viewModel.colorName,
            onValueChange = { viewModel.updateColorNameInput(it) },
            label = { Text("Color Name (Auto-filled)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = viewModel.colorHex,
            onValueChange = { viewModel.updateColorHexInput(it) },
            label = { Text("Color Hex Value") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.saveColor() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Color")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Saved Colors:",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(colors) { color ->
                val colorValue = parseColorSafely(color.hexValue)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(colorValue)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${color.name} (${color.hexValue})",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

// Helper function to safely parse colors outside of the Composable context
private fun parseColorSafely(hexColor: String): Color {
    return try {
        Color(android.graphics.Color.parseColor(hexColor))
    } catch (e: Exception) {
        Color.Gray // Fallback color if parsing fails
    }
}