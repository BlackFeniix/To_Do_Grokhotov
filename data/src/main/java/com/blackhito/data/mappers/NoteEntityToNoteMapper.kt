package com.blackhito.data.mappers

import com.blackhito.data.dataSource.room.NoteEntity
import com.blackhito.domain.model.Note

object NoteEntityToNoteMapper : IMapper<NoteEntity, Note> {
    override fun mapFrom(from: NoteEntity): Note =
        Note(
            id = from.id,
            title = from.title,
            content = from.content,
            timestamp = from.timestamp,
            status = from.status,
            attachments = from.attachments,
        )
}
