package com.tcc.meja_back.users.dto.converter

import com.tcc.meja_back.users.dto.request.UserRequestDTO
import com.tcc.meja_back.users.dto.response.UserResponseDTO
import com.tcc.meja_back.users.entity.UserEntity
import com.tcc.meja_back.users.entity.enums.UserRole
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class UserConverter {

    fun userRequestToEntity(userRequestDTO: UserRequestDTO, existingEntity: UserEntity?): UserEntity {
        return existingEntity?.copy(
            name = userRequestDTO.name ?: existingEntity.name,
            email = userRequestDTO.email ?: existingEntity.email,
            birthDate = userRequestDTO.birthDate?.atStartOfDay()?.toInstant(ZoneOffset.UTC) ?: existingEntity.birthDate,
            userRole = userRequestDTO.userRole ?: existingEntity.userRole,
            phone = userRequestDTO.phone ?: existingEntity.phone,
            cpfRg = userRequestDTO.cpfRg ?: existingEntity.cpfRg,
            synchronizedWithGAuth = userRequestDTO.synchronizedWithGAuth ?: existingEntity.synchronizedWithGAuth,
            updateDate = Instant.now(),
            token = userRequestDTO.token ?: existingEntity.token,
        ) ?: UserEntity(
            userId = UUID.randomUUID().toString(),
            name = userRequestDTO.name,
            email = userRequestDTO.email,
            birthDate = userRequestDTO.birthDate?.atStartOfDay()?.toInstant(ZoneOffset.UTC),
            userRole = userRequestDTO.userRole ?: UserRole.VISITOR,
            phone = userRequestDTO.phone,
            cpfRg = userRequestDTO.cpfRg,
            synchronizedWithGAuth = userRequestDTO.synchronizedWithGAuth ?: false,
            creationDate = Instant.now(),
            updateDate = Instant.now(),
            token = userRequestDTO.token,
        )
    }

    fun userEntityToResponse(userEntity: UserEntity): UserResponseDTO {
        return UserResponseDTO(
            userId = userEntity.userId ?: "",
            name = userEntity.name ?: "",
            email = userEntity.email ?: "",
            phone = userEntity.phone,
            cpfRg = userEntity.cpfRg,
            birthDate = userEntity.birthDate?.atZone(ZoneOffset.UTC)?.toLocalDate() ?: LocalDate.now(),
            userRole = userEntity.userRole?.name ?: UserRole.VISITOR.name,
            synchronizedWithGAuth = userEntity.synchronizedWithGAuth,
            token = userEntity.token
        )
    }
}
