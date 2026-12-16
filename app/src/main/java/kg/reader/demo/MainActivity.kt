package kg.reader.demo

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kg.reader.demo.data.AppData
import kg.reader.demo.ui.LoadingScreen
import kg.reader.demo.ui.library.LibraryScreen
import kg.reader.demo.ui.library.LibraryViewModel
import kg.reader.demo.ui.reader.ReaderScreen
import kg.reader.demo.ui.reader.ReaderViewModel
import kg.reader.demo.ui.theme.KyrgyzReaderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lightBars = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = lightBars, navigationBarStyle = lightBars)
        setContent { KyrgyzReaderTheme { App() } }
    }
}

/** Connects ViewModels to screens and decides which screen is open. */
@Composable
fun App() {
    val libraryViewModel = viewModel { LibraryViewModel(AppData.repository) }
    val library by libraryViewModel.uiState.collectAsStateWithLifecycle()
    var openTitle by rememberSaveable { mutableStateOf<String?>(null) }
    val article = library.articles.find { it.title == openTitle }

    if (library.isLoading) {
        LoadingScreen()
    } else if (article == null) {
        LibraryScreen(
            state = library,
            onLevelClick = libraryViewModel::selectLevel,
            onArticleClick = { openTitle = it.title }
        )
    } else {
        val readerViewModel = viewModel(key = article.title) { ReaderViewModel(article, AppData.repository) }
        val reader by readerViewModel.uiState.collectAsStateWithLifecycle()
        BackHandler { openTitle = null }
        ReaderScreen(
            state = reader,
            onBack = { openTitle = null },
            onWordClick = readerViewModel::onWordTapped,
            onCloseWord = readerViewModel::closeWord
        )
    }
}
