package com.tcc.meja_back.users.service

import com.tcc.meja_back.exceptions.ResourceNotFoundException
import com.tcc.meja_back.users.dto.converter.VolunteerConverter
import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO
import com.tcc.meja_back.users.entity.VolunteerEntity
import com.tcc.meja_back.users.repository.VolunteerRepository
import org.springframework.stereotype.Service

@Service
class VolunteerService(
    private val volunteerRepository: VolunteerRepository,
    private val volunteerConverter: VolunteerConverter,
) : IVolunteerService {

    override fun saveVolunteer(volunteerRequestDTO: VolunteerRequestDTO): VolunteerResponseDTO {
        val existingVolunteerEntity = volunteerRequestDTO.volunteerId?.let { getVolunteerByIdFromRepository(it) }

        val editedVolunteerEntity = volunteerConverter.volunteerRequestToEntity(
            volunteerRequestDTO = volunteerRequestDTO,
            existingVolunteerEntity = existingVolunteerEntity
        )

        volunteerRepository.saveVolunteer(editedVolunteerEntity)
        return volunteerConverter.volunteerEntityToResponse(editedVolunteerEntity)
    }

    override fun getVolunteer(volunteerRequestDTO: VolunteerRequestDTO): VolunteerResponseDTO? {
        val volunteerEntity = volunteerRequestDTO.volunteerId?.let { volunteerRepository.findVolunteerById(it) }
            ?: throw ResourceNotFoundException("Volunteer not found for search: $volunteerRequestDTO")
        return volunteerEntity.let { volunteerConverter.volunteerEntityToResponse(it) }
    }

    override fun getAllVolunteers(): List<VolunteerResponseDTO> {
        val volunteerEntities = volunteerRepository.findAllVolunteers()
        return if (volunteerEntities.isNotEmpty()) {
            volunteerEntities.map(volunteerConverter::volunteerEntityToResponse)
        } else {
            emptyList()
        }
    }

    override fun deleteVolunteerById(volunteerRequestDTO: VolunteerRequestDTO) {
        volunteerRepository.deleteVolunteerById(volunteerRequestDTO.volunteerId!!)
    }

    override fun deleteVolunteerByUserId(userId: String) {
        volunteerRepository.deleteVolunteerByUserId(userId)
    }

    private fun getVolunteerByIdFromRepository(id: String): VolunteerEntity? {
        return volunteerRepository.findVolunteerById(id)
    }
}
