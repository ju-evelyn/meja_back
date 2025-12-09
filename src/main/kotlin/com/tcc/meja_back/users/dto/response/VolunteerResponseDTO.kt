package com.tcc.meja_back.users.dto.response

data class VolunteerResponseDTO(
    val volunteerId: String,
    val userId: String?,
    val name: String?,
    val role: String,
    val committee: String,
)
