package tv.kinohub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Home() } }
    }
}

@Composable
private fun Home() {
    var about by rememberSaveable { mutableStateOf(false) }
    val button = remember { FocusRequester() }
    BackHandler(enabled = about) { about = false }
    Column(
        Modifier.fillMaxSize().background(Color(0xff10202c)).padding(48.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("KinoHub TV", color = Color.White, style = MaterialTheme.typography.displayMedium)
        Text(stringResource(if (about) R.string.details else R.string.library_empty), color = Color.White)
        Button(onClick = { about = !about }, modifier = Modifier.focusRequester(button)) {
            Text(stringResource(if (about) R.string.back else R.string.about))
        }
    }
    LaunchedEffect(about) { button.requestFocus() }
}
