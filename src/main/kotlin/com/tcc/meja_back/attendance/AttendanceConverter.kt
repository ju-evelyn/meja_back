package com.tcc.meja_back.attendance

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class AttendanceConverter {
    fun attendanceRequestToEntity(attendanceRequestDTO: AttendanceRequestDTO): AttendanceEntity {
        return AttendanceEntity(
            attendanceId = UUID.randomUUID().toString(),
            lectureId = attendanceRequestDTO.lecture?.lectureId,
            lectureName = attendanceRequestDTO.lecture?.name,
            userId = attendanceRequestDTO.user?.userId,
            userName = attendanceRequestDTO.user?.name,
            creationDate = Instant.now(),
            rate = attendanceRequestDTO.rate,
            comment = attendanceRequestDTO.comment
        )
    }

    fun attendanceEntityToResponse(attendanceEntity: AttendanceEntity): AttendanceResponseDTO {
        return AttendanceResponseDTO(
            attendanceId = attendanceEntity.attendanceId,
            lectureId = attendanceEntity.lectureId,
            lectureName = attendanceEntity.lectureName,
            userId = attendanceEntity.userId,
            userName = attendanceEntity.userName,
            creationDate = LocalDate.ofInstant(attendanceEntity.creationDate, ZoneOffset.UTC),
            rate = attendanceEntity.rate
        )
    }
}