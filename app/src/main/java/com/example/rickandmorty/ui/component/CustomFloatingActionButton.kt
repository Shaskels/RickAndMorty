package com.example.rickandmorty.ui.component

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter

@Composable
fun CustomFloatingActionButton(onClick: () -> Unit, icon: Painter, contentDescription: String) {
    FloatingActionButton(
        onClick = onClick,
        shape = CircleShape,
        containerColor = Color.DarkGray,
        contentColor = Color.White
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription
        )
    }
}