package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO

interface IUserVolunteerService {
    fun registerVolunteerAndUpdateUser(volunteerDTO: VolunteerRequestDTO): VolunteerResponseDTO
    fun deleteVolunteerAndUpdateUser(volunteerDTO: VolunteerRequestDTO)
}