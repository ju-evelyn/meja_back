package com.tcc.meja_back.users_tests.converter

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.dto.converter.VolunteerConverter
import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.entity.VolunteerEntity
import com.tcc.meja_back.users.entity.enums.VolunteerCommittee
import com.tcc.meja_back.users.entity.enums.VolunteerRole
import java.time.Instant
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
class VolunteerConverterTest {

    private val volunteerConverter = VolunteerConverter()

    @Test
    fun `volunteerEntityToResponse should convert Entity to ResponseDTO`() {
        val volunteerEntity = mockVolunteerEntity

        val result = volunteerConverter.volunteerEntityToResponse(volunteerEntity)

        assertEquals(volunteerEntity.userId, result.userId)
        assertEquals(volunteerEntity.role.toString(), result.role)
        assertEquals(volunteerEntity.committee.toString(), result.committee)
    }
    private val mockVolunteerEntity = VolunteerEntity(
        volunteerId = UUID.randomUUID().toString(),
        userId = "1",
        role = VolunteerRole.TRAINEE,
        committee = VolunteerCommittee.ARTS,
        creationDate = Instant.now(),
        updateDate = Instant.now()
    )
}