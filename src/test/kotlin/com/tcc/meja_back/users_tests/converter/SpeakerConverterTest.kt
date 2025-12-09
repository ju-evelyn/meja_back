package com.tcc.meja_back.users_tests.converter

import com.tcc.meja_back.FirestoreTestConfig
import com.tcc.meja_back.users.dto.converter.SpeakerConverter
import com.tcc.meja_back.users.dto.request.SpeakerDTO
import com.tcc.meja_back.users.entity.SpeakerEntity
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
class SpeakerConverterTest {

    private val speakerConverter = SpeakerConverter()

    @Test
    fun `speakerDtoToEntity should convert DTO to Entity when Entity is null`() {
        val speakerDTO = mockSpeakerDTO

        val result = speakerConverter.speakerDtoToEntity(speakerDTO, null)

        assertEquals(speakerDTO.userId, result.userId)
        assertEquals(speakerDTO.interests, result.interests)
    }

    @Test
    fun `speakerEntityToDto should convert Entity to DTO`() {
        val speakerEntity = mockSpeakerEntity

        val result = speakerConverter.speakerEntityToDto(speakerEntity)

        assertEquals(speakerEntity.userId, result.userId)
        assertEquals(speakerEntity.interests, result.interests)
    }

    private val mockSpeakerDTO = SpeakerDTO(
        speakerId = null,
        userId = "1",
        interests = null,
        name = "name"
    )

    private val mockSpeakerEntity = SpeakerEntity(
        speakerId = UUID.randomUUID().toString(),
        userId = "1",
        interests = listOf("interest 1", "interest 2"),
        creationDate = Instant.now(),
        updateDate = Instant.now()
    )
}