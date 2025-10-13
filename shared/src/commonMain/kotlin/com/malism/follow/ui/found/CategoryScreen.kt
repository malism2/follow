package com.malism.follow.ui.found

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.categories
import com.malism.follow.shared.resources.sh_category
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.ui.Topbar
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource

val Categories = arrayOf(
    "popular",
    "social-media",
    "new-media",
    "traditional-media",
    "bbs",
    "blog",
    "programming",
    "design",
    "live",
    "multimedia",
    "picture",
    "anime",
    "software",
    "shopping",
    "game",
    "reading",
    "journal",
    "finance",
)

val CategoryTags = arrayOf(
    "⭐️",
    "💬",
    "📣",
    "📰",
    "💭",
    "✍️",
    "💻",
    "🎨",
    "📺",
    "🎞️",
    "🖼️",
    "🌸",
    "🔄",
    "🛍️",
    "🎮",
    "📖",
    "📓",
    "💰",
)

val CategoryColors = arrayOf(
    Color(236, 217, 156, 255),
    Color(66, 165, 245),
    Color(255, 112, 67),
    Color(189, 189, 189),
    Color(255, 183, 77),
    Color(171, 71, 188),
    Color(102, 187, 106),
    Color(236, 64, 122),
    Color(239, 83, 80),
    Color(255, 138, 101),
    Color(38, 166, 154),
    Color(240, 98, 146),
    Color(120, 144, 156),
    Color(238, 174, 36),
    Color(126, 87, 194),
    Color(63, 139, 183),
    Color(161, 136, 127),
    Color(129, 199, 132),
)

@Composable
fun CategoryScreen(nav: NavHostController = LocalNavController.current) {
    val categories = stringArrayResource(Res.array.categories)

    Scaffold(
        topBar = {
            Topbar(
                title = stringResource(Res.string.sh_category),
                showBack = true,
                nav = nav
            )
        }
    ) {
        LazyVerticalGrid(
            modifier = Modifier.padding(it),
            columns = GridCells.Fixed(2),
        ) {
            items(categories.size) { i ->
                CategoryItem(
                    nav = nav,
                    name = Categories[i],
                    display = categories[i],
                    tag = CategoryTags[i],
                    color = CategoryColors[i],
                )
            }
        }
    }
}

@Composable
private fun CategoryItem(nav: NavHostController, name: String, display: String, tag: String, color: Color) {
    Column(
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp).background(
            brush = Brush.horizontalGradient(listOf(color, color.copy(alpha = 0.8f))),
            shape = RoundedCornerShape(16.dp)
        ).clickable {
            nav.navigate(Router.Discover(display,name))
        },
    ) {
        Text(
            modifier = Modifier.align(Alignment.End).padding(top = 8.dp).alpha(0.3f),
            text = tag,
            color = color,
            fontSize = 36.sp
        )
        Text(
            modifier = Modifier.padding(start = 16.dp, top = 16.dp),
            text = tag,
            fontSize = 24.sp
        )
        Text(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp),
            style = MaterialTheme.typography.titleMedium.copy(color = Color.White),
            text = name
        )
    }
}