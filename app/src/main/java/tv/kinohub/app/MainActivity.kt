package tv.kinohub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val focus = remember { FocusRequester() }
                    var section by remember { mutableStateOf("Главная") }
                    Column(Modifier.padding(40.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
                        Text("KinoHub TV", style = MaterialTheme.typography.headlineLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            listOf("Главная", "Поиск", "Избранное", "Настройки").forEachIndexed { index, name ->
                                Button(onClick = { section = name }, modifier = if (index == 0) Modifier.focusRequester(focus) else Modifier) { Text(name) }
                            }
                        }
                        Text(section, style = MaterialTheme.typography.headlineMedium)
                        Text("Базовая версия. Источники пока не подключены.")
                    }
                    LaunchedEffect(Unit) { focus.requestFocus() }
                }
            }
        }
    }
}
