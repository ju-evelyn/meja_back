package com.tcc.meja_back.users.service

import com.tcc.meja_back.exceptions.ResourceNotFoundException
import com.tcc.meja_back.users.dto.converter.UserConverter
import com.tcc.meja_back.users.dto.request.UserRequestDTO
import com.tcc.meja_back.users.dto.response.UserResponseDTO
import com.tcc.meja_back.users.entity.UserEntity
import com.tcc.meja_back.users.entity.enums.UserRole
import com.tcc.meja_back.users.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val userConverter: UserConverter,
    private val volunteerService: IVolunteerService,
    private val speakerService: ISpeakerService
) : IUserService, IUserRoleService {

    override fun saveUser(userRequestDTO: UserRequestDTO): UserResponseDTO {
        val existingEntity = userRequestDTO.userId?.let { userRepository.findUserById(it) }
        val userEntity = userConverter.userRequestToEntity(userRequestDTO, existingEntity)
        userRepository.saveUser(userEntity)
        return userConverter.userEntityToResponse(userEntity)
    }

    override fun getUser(userRequestDTO: UserRequestDTO): UserResponseDTO? {
        val userEntity = userRequestDTO.userId?.let { userRepository.findUserById(it) }
            ?: userRequestDTO.email?.let { userRepository.findUserByEmail(it) }
            ?: userRequestDTO.cpfRg?.let { userRepository.findUserByCpfRg(it) }
            ?: throw ResourceNotFoundException("User not found for request: $userRequestDTO")
        return userEntity.let { userConverter.userEntityToResponse(it) }
    }

    override fun getAllUsers(): List<UserResponseDTO> {
        val userEntities = userRepository.findAllUsers()
        return userEntities.map { userConverter.userEntityToResponse(it) }
    }

    override fun deleteUser(userRequestDTO: UserRequestDTO) {
        val userId = userRequestDTO.userId!!
        volunteerService.deleteVolunteerByUserId(userId)
        speakerService.deleteSpeakerByUserId(userId)
        userRepository.deleteUserById(userId)
    }

    override fun updateUserRole(userId: String, userRole: UserRole) {
        val userEntity = getUserByIdFromRepository(userId)
        if (userEntity != null && userEntity.userRole != userRole) {
            userEntity.userRole = userRole
            userRepository.saveUser(userEntity)
        }
    }

    private fun getUserByIdFromRepository(userId: String): UserEntity? {
        return userRepository.findUserById(userId)
    }

    fun getUsersTokens(): List<String>{
        val userEntities = userRepository.findAllUsers()
        return userEntities.mapNotNull { it.token }
    }
}
