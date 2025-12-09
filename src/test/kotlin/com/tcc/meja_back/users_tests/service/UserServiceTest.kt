package com.tcc.meja_back.users_tests.service

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.dto.converter.UserConverter
import com.tcc.meja_back.users.dto.request.UserRequestDTO
import com.tcc.meja_back.users.dto.response.UserResponseDTO
import com.tcc.meja_back.users.entity.UserEntity
import com.tcc.meja_back.users.entity.enums.UserRole
import com.tcc.meja_back.users.repository.UserRepository
import com.tcc.meja_back.users.service.SpeakerService
import com.tcc.meja_back.users.service.UserService
import com.tcc.meja_back.users.service.VolunteerService
import java.time.Instant
import java.time.LocalDate
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.times
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles

@ExtendWith(MockitoExtension::class)
@ActiveProfiles("test")
@Import(FirestoreTestConfig::class)
class UserServiceTest {

    @Mock
    private lateinit var volunteerService: VolunteerService

    @Mock
    private lateinit var speakerService: SpeakerService

    @Mock
    private lateinit var userConverter: UserConverter

    @Mock
    private lateinit var userRepository: UserRepository

    @InjectMocks
    private lateinit var userService: UserService

}