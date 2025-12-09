package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.UserRequestDTO
import com.tcc.meja_back.users.dto.response.UserResponseDTO
import com.tcc.meja_back.users.entity.enums.UserRole

interface IUserService {
    fun saveUser(userRequestDTO: UserRequestDTO): UserResponseDTO
    fun getUser(userRequestDTO: UserRequestDTO): UserResponseDTO?
    fun getAllUsers(): List<UserResponseDTO>
    fun deleteUser(userRequestDTO: UserRequestDTO)
}

interface IUserRoleService {
    fun updateUserRole(userId: String, userRole: UserRole)
}