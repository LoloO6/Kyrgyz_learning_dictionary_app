package kg.reader.demo.ui.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kg.reader.demo.data.Article
import kg.reader.demo.data.ReaderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Everything the library screen needs to draw itself. */
data class LibraryUiState(
    val isLoading: Boolean = true,
    val articles: List<Article> = emptyList(),
    val selectedLevel: String? = null, // null = show all
) {
    val levels: List<String> get() = articles.map { it.level }.distinct().sorted()
    val visibleArticles: List<Article>
        get() = articles.filter { selectedLevel == null || it.level == selectedLevel }
}

// VIEWMODEL: holds the state and reacts to the user. It knows nothing about colors or buttons.
class LibraryViewModel(private val repository: ReaderRepository) : ViewModel() {

    // Only the ViewModel can change _uiState. The screen can only read uiState.
    private val _uiState = MutableStateFlow(LibraryUiState())
    val uiState: StateFlow<LibraryUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val articles = repository.getArticles()
            _uiState.update { it.copy(isLoading = false, articles = articles) }
        }
    }

    fun selectLevel(level: String?) {
        _uiState.update { it.copy(selectedLevel = level) }
    }
}
