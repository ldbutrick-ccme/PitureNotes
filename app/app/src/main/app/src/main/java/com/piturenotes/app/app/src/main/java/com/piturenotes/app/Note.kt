package com.piturenotes.app

import androidx.compose.ui.graphics.Color

data class Note(
    val id: Long = System.currentTimeMillis(),
    val title: String = "",
    val content: String = "",
    val color: Long = 0xFFFFF2A6,
    val photoUris: List<String> = emptyList(),
    val isPinned: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
