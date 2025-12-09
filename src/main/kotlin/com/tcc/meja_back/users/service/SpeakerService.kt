package com.tcc.meja_back.users.service

import com.tcc.meja_back.exceptions.ResourceNotFoundException
import com.tcc.meja_back.users.dto.converter.SpeakerConverter
import com.tcc.meja_back.users.dto.request.SpeakerDTO
import com.tcc.meja_back.users.repository.SpeakerRepository
import org.springframework.stereotype.Service

@Service
class SpeakerService(
    private val speakerRepository: SpeakerRepository,
    private val speakerConverter: SpeakerConverter,
) : ISpeakerService {

    override fun saveSpeaker(speakerDTO: SpeakerDTO): SpeakerDTO {
        val existingSpeakerEntity = speakerDTO.speakerId?.let { speakerRepository.findSpeakerById(it) }

        val editedSpeakerEntity = speakerConverter.speakerDtoToEntity(
            speakerDTO = speakerDTO,
            existingSpeakerEntity = existingSpeakerEntity
        )

        speakerRepository.saveSpeaker(editedSpeakerEntity)
        return speakerConverter.speakerEntityToDto(editedSpeakerEntity)
    }

    override fun getSpeaker(speakerDTO: SpeakerDTO): SpeakerDTO? {
        val speakerEntity = speakerDTO.speakerId?.let { speakerRepository.findSpeakerById(it) }
            ?: throw ResourceNotFoundException("Speaker not found for search: $speakerDTO")
        return speakerEntity.let { speakerConverter.speakerEntityToDto(it) }
    }

    override fun getAllSpeakers(): List<SpeakerDTO> {
        val speakerEntities = speakerRepository.findAllSpeakers()
        return speakerEntities.map(speakerConverter::speakerEntityToDto)
    }

    override fun deleteSpeakerById(speakerDTO: SpeakerDTO) {
        speakerRepository.deleteSpeakerById(speakerDTO.speakerId!!)
    }

    override fun deleteSpeakerByUserId(userId: String) {
        speakerRepository.deleteSpeakerByUserId(userId)
    }
}
