package com.tcc.meja_back.users.dto.converter

import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO
import com.tcc.meja_back.users.entity.VolunteerEntity
import java.time.Instant
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class VolunteerConverter {

    fun volunteerRequestToEntity(
        volunteerRequestDTO: VolunteerRequestDTO,
        existingVolunteerEntity: VolunteerEntity?
    ): VolunteerEntity {
        return existingVolunteerEntity?.copy(
            role = volunteerRequestDTO.role ?: existingVolunteerEntity.role,
            committee = volunteerRequestDTO.committee ?: existingVolunteerEntity.committee,
            updateDate = Instant.now()
        ) ?: VolunteerEntity(
            volunteerId = UUID.randomUUID().toString(),
            userId = volunteerRequestDTO.userId,
            name = volunteerRequestDTO.name,
            role = volunteerRequestDTO.role,
            committee = volunteerRequestDTO.committee,
            creationDate = Instant.now(),
            updateDate = Instant.now()
        )
    }

    fun volunteerEntityToResponse(volunteerEntity: VolunteerEntity): VolunteerResponseDTO {
        return VolunteerResponseDTO(
            volunteerId = volunteerEntity.volunteerId ?: "",
            userId = volunteerEntity.userId ?: "",
            role = volunteerEntity.role?.name ?: "",
            committee = volunteerEntity.committee?.name ?: "",
            name = volunteerEntity.name ?: "",
        )
    }
}
