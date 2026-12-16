package kg.reader.demo.ui.reader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kg.reader.demo.data.Article
import kg.reader.demo.data.ReaderRepository
import kg.reader.demo.data.WordResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** One piece of the text: "көп." is shown, "көп" is looked up. */
data class TextPiece(val shown: String, val word: String)

data class ReaderUiState(
    val title: String = "",
    val level: String = "",
    val pieces: List<TextPiece> = emptyList(),
    val selectedIndex: Int? = null,      // which word is highlighted
    val wordResult: WordResult? = null,  // not null = the bottom sheet is open
)

class ReaderViewModel(
    article: Article,
    private val repository: ReaderRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ReaderUiState(title = article.title, level = article.level, pieces = splitText(article.text))
    )
    val uiState: StateFlow<ReaderUiState> = _uiState.asStateFlow()

    fun onWordTapped(index: Int) {
        val word = _uiState.value.pieces[index].word
        viewModelScope.launch {
            val result = repository.findRoot(word)
            _uiState.update { it.copy(selectedIndex = index, wordResult = result) }
        }
    }

    fun closeWord() {
        _uiState.update { it.copy(selectedIndex = null, wordResult = null) }
    }

    private fun splitText(text: String): List<TextPiece> =
        text.split(Regex("\\s+"))
            .filter { it.isNotBlank() }
            .map { TextPiece(shown = it, word = it.trim { c -> !c.isLetter() }) }
}
