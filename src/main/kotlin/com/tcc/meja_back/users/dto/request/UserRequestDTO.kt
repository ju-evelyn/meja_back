package com.tcc.meja_back.users.dto.request

import com.tcc.meja_back.users.entity.enums.UserRole
import java.time.LocalDate

data class UserRequestDTO(
    val userId: String?,
    val name: String?,
    val email: String?,
    val phone: String?,
    val cpfRg: String?,
    val birthDate: LocalDate?,
    val userRole: UserRole?,
    val synchronizedWithGAuth: Boolean?,
    val token: String?
)
