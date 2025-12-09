package com.tcc.meja_back.lectures

import java.time.Instant
import java.time.ZoneId
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class LectureConverter {

    fun lectureDtoToEntity(lectureDTO: LectureDTO, lectureEntity: LectureEntity?): LectureEntity {
        return if (lectureEntity != null) {
            LectureEntity(
                lectureId = lectureEntity.lectureId,
                speakerId = lectureDTO.speakerId ?: lectureEntity.speakerId,
                name = lectureDTO.name ?: lectureEntity.name,
                date = lectureDTO.date?.atStartOfDay(ZoneId.of("America/Sao_Paulo"))?.toInstant()
                    ?: lectureEntity.date,  // Condicional para o campo `date`
                ratingAverage = lectureEntity.ratingAverage,
                qrCode = lectureEntity.qrCode,
                creationDate = lectureEntity.creationDate,
                updateDate = Instant.now()
            )
        } else {
            LectureEntity(
                lectureId = UUID.randomUUID().toString(),
                speakerId = lectureDTO.speakerId,
                name = lectureDTO.name!!,
                date = lectureDTO.date!!.atStartOfDay(ZoneId.of("America/Sao_Paulo"))?.toInstant(),
                ratingAverage = null,
                qrCode = null,
                creationDate = Instant.now(),
                updateDate = Instant.now()
            )
        }
    }

    fun lectureEntityToDto(lectureEntity: LectureEntity): LectureDTO {
        return LectureDTO(
            lectureId = lectureEntity.lectureId,
            speakerId = lectureEntity.speakerId,
            name = lectureEntity.name,
            date = lectureEntity.date?.atZone(ZoneId.of("America/Sao_Paulo"))?.toLocalDate(),
            ratingAverage = lectureEntity.ratingAverage,
            qrCode = lectureEntity.qrCode
        )
    }
}