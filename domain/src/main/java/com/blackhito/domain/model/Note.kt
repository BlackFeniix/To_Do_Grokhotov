package com.blackhito.domain.model

data class Note(
    val id: Long = 0,
    val title: String = "",
    val content: String ="",
    val timestamp: Long = 0,
    val status: NoteStatus = NoteStatus.INACTIVE,
    val attachments: List<String> = emptyList(),
)
