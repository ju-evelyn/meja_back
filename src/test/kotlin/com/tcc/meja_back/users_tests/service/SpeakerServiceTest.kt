package com.tcc.meja_back.users_tests.service

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.dto.converter.SpeakerConverter
import com.tcc.meja_back.users.dto.request.SpeakerDTO
import com.tcc.meja_back.users.entity.SpeakerEntity
import com.tcc.meja_back.users.repository.SpeakerRepository
import com.tcc.meja_back.users.service.SpeakerService
import java.time.Instant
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
class SpeakerServiceTest {

    @Mock
    private lateinit var speakerRepository: SpeakerRepository

    @Mock
    private lateinit var speakerConverter: SpeakerConverter

    @InjectMocks
    private lateinit var speakerService: SpeakerService

}