package com.tcc.meja_back.users_tests.converter

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.dto.converter.UserConverter
import com.tcc.meja_back.users.dto.request.UserRequestDTO
import com.tcc.meja_back.users.dto.response.UserResponseDTO
import com.tcc.meja_back.users.entity.UserEntity
import com.tcc.meja_back.users.entity.enums.UserRole
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.UUID
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles

@ExtendWith(MockitoExtension::class)
@ActiveProfiles("test")
@Import(FirestoreTestConfig::class)
class UserConverterTests {

}