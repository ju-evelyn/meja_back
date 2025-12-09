package com.tcc.meja_back

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles

@ExtendWith(MockitoExtension::class)
@ActiveProfiles("test")
@Import(FirestoreTestConfig::class)
class MejaBackApplicationTests {

    @Test
    fun contextLoads() {
    }
}
