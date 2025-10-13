package com.malism.widget.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.ColorPainter
import com.malism.widget.resources.Res
import com.malism.widget.resources.wt_load_fail
import com.malism.widget.resources.wt_load_fail_2
import org.jetbrains.compose.resources.painterResource

@Composable
fun placeHolder() = ColorPainter(MaterialTheme.colorScheme.onSurfaceVariant)

@Composable
fun errorHolder() = painterResource(Res.drawable.wt_load_fail)

@Composable
fun errorHolder2() = painterResource(Res.drawable.wt_load_fail_2)