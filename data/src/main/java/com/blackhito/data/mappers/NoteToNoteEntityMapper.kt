package com.blackhito.data.mappers

import com.blackhito.data.dataSource.room.NoteEntity
import com.blackhito.domain.model.Note

object NoteToNoteEntityMapper: IMapper<Note, NoteEntity> {
    override fun mapFrom(from: Note): NoteEntity =
        NoteEntity(
            id = from.id,
            title = from.title,
            content = from.content,
            timestamp = from.timestamp,
            status = from.status,
            attachments = from.attachments,
        )
}
