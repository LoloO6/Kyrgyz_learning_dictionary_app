package kg.reader.demo.ui.library

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kg.reader.demo.R
import kg.reader.demo.data.Article
import kg.reader.demo.ui.theme.BrandBlue
import kg.reader.demo.ui.theme.CardGray
import kg.reader.demo.ui.theme.LightBlue
import kg.reader.demo.ui.theme.TextGray

// VIEW: draws the state and reports taps. It makes no decisions.
@Composable
fun LibraryScreen(
    state: LibraryUiState,
    onLevelClick: (String?) -> Unit,
    onArticleClick: (Article) -> Unit,
) {
    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.splash_emblem),
                        contentDescription = null,
                        modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp))
                    )
                    Text("Kyrgyz Reader", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LevelChip("All", state.selectedLevel == null) { onLevelClick(null) }
                    state.levels.forEach { level ->
                        LevelChip(level, state.selectedLevel == level) { onLevelClick(level) }
                    }
                }
            }
            items(state.visibleArticles) { article ->
                ArticleCard(article, onClick = { onArticleClick(article) })
            }
        }
    }
}

@Composable
private fun LevelChip(text: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(text, fontWeight = FontWeight.Bold) },
        shape = RoundedCornerShape(50),
        border = null,
        colors = FilterChipDefaults.filterChipColors(
            containerColor = LightBlue,
            labelColor = BrandBlue,
            selectedContainerColor = BrandBlue,
            selectedLabelColor = Color.White
        )
    )
}

@Composable
private fun ArticleCard(article: Article, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = CardGray)
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(article.level, color = BrandBlue, fontWeight = FontWeight.Bold)
            Text(article.title, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(article.text, color = TextGray, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}
