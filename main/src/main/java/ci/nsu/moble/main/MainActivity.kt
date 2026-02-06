package ci.nsu.moble.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ci.nsu.moble.main.ui.theme.PracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ColorSearchApp()
                }
            }
        }
    }
}

// Определяем цвета как на картинке
val colorMap = mapOf(
    "Red" to Color(0xFFF44336),
    "Orange" to Color(0xFFFF9800),
    "Yellow" to Color(0xFFFFEB3B),
    "Green" to Color(0xFF4CAF50),
    "Blue" to Color(0xFF2196F3),
    "Indigo" to Color(0xFF3F51B5),
    "Violet" to Color(0xFF9C27B0)
)

@Composable
fun ColorSearchApp() {
    var searchText by remember { mutableStateOf("") }
    var foundColor by remember { mutableStateOf<Color?>(null) }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Поле поиска
        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Введите название цвета") },
            placeholder = { Text("Например: Green") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            )
        )

        Spacer(Modifier.height(24.dp))

        // Кнопка поиска
        Button(
            onClick = {
                val colorName = searchText.trim()
                if (colorName.isEmpty()) {
                    message = "Введите название цвета"
                    foundColor = null
                    return@Button
                }

                val color = colorMap[colorName]
                if (color != null) {
                    foundColor = color
                    message = "Цвет '$colorName' найден!"
                } else {
                    foundColor = null
                    message = "Цвет '$colorName' не найден"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Найти цвет")
        }

        Spacer(Modifier.height(24.dp))

        // Отображение найденного цвета
        if (foundColor != null) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .background(foundColor!!)
                    .border(
                        width = 4.dp,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                        shape = CircleShape
                    )
            ) {
                Text(
                    text = searchText,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        } else {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                        shape = CircleShape
                    )
            ) {
                Text(
                    text = if (foundColor == null && message.isNotEmpty()) "?" else "Цвет",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Сообщение о результате
        Text(
            text = message,
            color = if (foundColor != null) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(Modifier.height(32.dp))

        // Список доступных цветов
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Доступные цвета:",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Отображаем все цвета из списка
            colorMap.keys.forEach { colorName ->
                ColorRowItem(
                    colorName = colorName,
                    colorValue = colorMap[colorName]!!,
                    onColorSelected = {
                        searchText = colorName
                        // Автоматически ищем при клике
                        val color = colorMap[colorName]
                        if (color != null) {
                            foundColor = color
                            message = "Цвет '$colorName' найден!"
                        }
                    }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Подсказка
        Text(
            text = "Можно ввести название или кликнуть на цвет из списка",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun ColorRowItem(
    colorName: String,
    colorValue: Color,
    onColorSelected: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onColorSelected() }
            .padding(vertical = 8.dp)
    ) {
        // Круг с цветом
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(colorValue)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = CircleShape
                )
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Название цвета
        Text(
            text = colorName,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ColorSearchAppPreview() {
    PracticeTheme {
        ColorSearchApp()
    }
}