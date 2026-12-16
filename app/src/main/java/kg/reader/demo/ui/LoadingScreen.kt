package kg.reader.demo.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kg.reader.demo.R
import kg.reader.demo.ui.theme.BrandBlue
import kg.reader.demo.ui.theme.Cream

@Composable
fun LoadingScreen() {
    Column(
        modifier = Modifier.fillMaxSize().background(Cream),
        verticalArrangement = Arrangement.spacedBy(40.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.splash_emblem),
            contentDescription = null,
            modifier = Modifier.size(200.dp).clip(RoundedCornerShape(44.dp))
        )
        CircularProgressIndicator(color = BrandBlue, modifier = Modifier.size(48.dp))
    }
}
