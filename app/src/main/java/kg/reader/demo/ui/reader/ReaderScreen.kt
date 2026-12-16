package kg.reader.demo.ui.reader

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kg.reader.demo.data.WordResult
import kg.reader.demo.ui.theme.BrandBlue
import kg.reader.demo.ui.theme.HighlightYellow
import kg.reader.demo.ui.theme.TextGray

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReaderScreen(
    state: ReaderUiState,
    onBack: () -> Unit,
    onWordClick: (Int) -> Unit,
    onCloseWord: () -> Unit,
) {
    Scaffold { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            TextButton(onClick = onBack) { Text("← Back", fontSize = 16.sp) }
            Text(state.level, color = BrandBlue, fontWeight = FontWeight.Bold)
            Text(state.title, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(
                "Tap any word to see its root",
                color = TextGray,
                modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                state.pieces.forEachIndexed { index, piece ->
                    Text(
                        text = piece.shown,
                        fontSize = 22.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (index == state.selectedIndex) HighlightYellow else Color.Transparent)
                            .clickable(enabled = piece.word.isNotEmpty()) { onWordClick(index) }
                            .padding(horizontal = 2.dp, vertical = 3.dp)
                    )
                }
            }
        }
    }

    state.wordResult?.let { result ->
        ModalBottomSheet(onDismissRequest = onCloseWord, containerColor = Color.White) {
            WordSheet(result)
        }
    }
}

@Composable
private fun WordSheet(result: WordResult) {
    Column(
        Modifier.fillMaxWidth().padding(start = 24.dp, end = 24.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(result.form, fontSize = 18.sp, color = TextGray)
        if (result.lemma != null) {
            Text(result.lemma.root, fontSize = 42.sp, fontWeight = FontWeight.Bold, color = BrandBlue)
            Text("EN: ${result.lemma.en}", fontSize = 19.sp)
            Text("RU: ${result.lemma.ru}", fontSize = 19.sp)
        } else {
            Text("No root yet", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        }
        Text(result.how, fontSize = 13.sp, color = TextGray, modifier = Modifier.padding(top = 10.dp))
    }
}
