package com.tcc.meja_back.users.dto.converter

import com.tcc.meja_back.users.dto.request.SpeakerDTO
import com.tcc.meja_back.users.entity.SpeakerEntity
import java.time.Instant
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class SpeakerConverter {

    fun speakerDtoToEntity(
        speakerDTO: SpeakerDTO,
        existingSpeakerEntity: SpeakerEntity?
    ): SpeakerEntity {
        return existingSpeakerEntity?.copy(
            interests = speakerDTO.interests ?: existingSpeakerEntity.interests,
            updateDate = Instant.now()  // Atualizando a data de modificação
        ) ?: SpeakerEntity(
            speakerId = UUID.randomUUID().toString(),
            userId = speakerDTO.userId,
            name = speakerDTO.name,
            interests = speakerDTO.interests,
            creationDate = Instant.now(),
            updateDate = Instant.now()
        )
    }

    fun speakerEntityToDto(speakerEntity: SpeakerEntity): SpeakerDTO {
        return SpeakerDTO(
            speakerId = speakerEntity.speakerId ?: "",
            userId = speakerEntity.userId ?: "",
            interests = speakerEntity.interests ?: emptyList(),
            name = speakerEntity.name ?: "",
        )
    }
}
