package com.tcc.meja_back.users_tests.controller

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.controller.InterestsController
import com.tcc.meja_back.users.entity.InterestEntity
import com.tcc.meja_back.users.service.InterestService
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.test.context.ActiveProfiles

@ExtendWith(MockitoExtension::class)
@ActiveProfiles("test")
@Import(FirestoreTestConfig::class)
class InterestsControllerTest {
}