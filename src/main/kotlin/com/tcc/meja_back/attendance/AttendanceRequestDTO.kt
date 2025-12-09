package com.tcc.meja_back.attendance

import com.tcc.meja_back.lectures.LectureDTO
import com.tcc.meja_back.users.dto.request.UserRequestDTO

data class AttendanceRequestDTO(
    val attendanceId: String? = null,
    val lecture: LectureDTO? = null,
    val user: UserRequestDTO? = null,
    val rate: Int? = null,
    val comment: String? = null,
)
