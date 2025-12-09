package com.tcc.meja_back.users_tests.service

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.dto.converter.VolunteerConverter
import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO
import com.tcc.meja_back.users.entity.VolunteerEntity
import com.tcc.meja_back.users.entity.enums.VolunteerCommittee
import com.tcc.meja_back.users.entity.enums.VolunteerRole
import com.tcc.meja_back.users.repository.VolunteerRepository
import com.tcc.meja_back.users.service.VolunteerService
import java.time.Instant
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles

@ExtendWith(MockitoExtension::class)
@ActiveProfiles("test")
@Import(FirestoreTestConfig::class)
class VolunteerServiceTest {

    @Mock
    private lateinit var volunteerConverter: VolunteerConverter

    @Mock
    private lateinit var volunteerRepository: VolunteerRepository

    @InjectMocks
    private lateinit var volunteerService: VolunteerService


    private val mockVolunteerEntity = VolunteerEntity(
        volunteerId = "2",
        userId = "1",
        role = VolunteerRole.TASKER,
        committee = VolunteerCommittee.ARTS,
        creationDate = Instant.now(),
        updateDate = Instant.now(),
    )
}