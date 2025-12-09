package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO

interface IVolunteerService {
    fun saveVolunteer(volunteerRequestDTO: VolunteerRequestDTO): VolunteerResponseDTO
    fun getVolunteer(volunteerRequestDTO: VolunteerRequestDTO): VolunteerResponseDTO?
    fun getAllVolunteers(): List<VolunteerResponseDTO>
    fun deleteVolunteerById(volunteerRequestDTO: VolunteerRequestDTO)
    fun deleteVolunteerByUserId(userId: String)
}
