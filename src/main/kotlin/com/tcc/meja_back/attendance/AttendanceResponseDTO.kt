package com.tcc.meja_back.attendance

import java.time.LocalDate

data class AttendanceResponseDTO(
    val attendanceId: String? = null,
    val lectureId: String? = null,
    val lectureName: String? = null,
    val userId: String? = null,
    val userName: String? = null,
    val creationDate: LocalDate? = null,
    val rate: Int? = null,
    val comment: String? = null,
)
