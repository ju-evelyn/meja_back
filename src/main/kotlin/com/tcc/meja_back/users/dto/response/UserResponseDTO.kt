package com.tcc.meja_back.users.dto.response

import java.time.LocalDate

data class UserResponseDTO(
    val userId: String?,
    val name: String?,
    val email: String?,
    val phone: String?,
    val cpfRg: String?,
    val birthDate: LocalDate?,
    val userRole: String,
    val synchronizedWithGAuth: Boolean?,
    val token: String?,
)
