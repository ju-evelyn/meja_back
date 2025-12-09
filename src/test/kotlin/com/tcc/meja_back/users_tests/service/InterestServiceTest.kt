package com.tcc.meja_back.users_tests.service

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.entity.InterestEntity
import com.tcc.meja_back.users.repository.InterestRepository
import com.tcc.meja_back.users.service.InterestService
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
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
class InterestServiceTest {

    @Mock
    private lateinit var interestRepository: InterestRepository

    @InjectMocks
    private lateinit var interestService: InterestService
}