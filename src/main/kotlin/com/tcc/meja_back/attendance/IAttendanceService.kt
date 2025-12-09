package com.tcc.meja_back.attendance

import com.tcc.meja_back.lectures.LectureDTO
import com.tcc.meja_back.users.dto.request.UserRequestDTO

interface IAttendanceCreationService {
    fun saveAttendance(attendanceRequestDTO: AttendanceRequestDTO): AttendanceResponseDTO
    fun saveAttendanceRate(attendanceRequestDTO: AttendanceRequestDTO): AttendanceResponseDTO
}

interface IAttendanceQueryService {
    fun getUserAttendanceList(userRequestDTO: UserRequestDTO): List<AttendanceResponseDTO>
    fun getLectureAttendanceList(lectureDTO: LectureDTO): List<AttendanceResponseDTO>
    fun getUserAttendanceWithoutRating(userRequestDTO: UserRequestDTO): List<AttendanceResponseDTO>
    fun getLectureAttendanceWithRating(lectureDTO: LectureDTO): List<AttendanceResponseDTO>
    fun getLectureMetrics(lectureDTO: LectureDTO): LectureMetricsDTO
    fun getUserAttendanceMetrics(userRequestDTO: UserRequestDTO): UserAttendanceMetricsDTO
}

interface IAttendanceDeletionService {
    fun deleteAttendance(attendanceRequestDTO: AttendanceRequestDTO)
}