package com.malism.follow.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_empty
import com.malism.follow.shared.resources.sh_ic_empty
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun Empty(text: String? = null) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.padding(top = 98.dp).size(240.dp),
            painter = painterResource(Res.drawable.sh_ic_empty),
            contentDescription = null
        )
        Text(
            modifier = Modifier.padding(top = 300.dp),
            text = text ?: stringResource(Res.string.sh_empty)
        )
    }
}