package com.tcc.meja_back.attendance

import com.tcc.meja_back.lectures.LectureDTO
import com.tcc.meja_back.users.dto.request.UserRequestDTO
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/attendance")
class AttendanceController(
    private val attendanceCreationService: IAttendanceCreationService,
    private val attendanceQueryService: IAttendanceQueryService,
    private val attendanceDeletionService: IAttendanceDeletionService
) {
    @PostMapping
    fun saveAttendance(@RequestBody attendanceRequestDTO: AttendanceRequestDTO): ResponseEntity<AttendanceResponseDTO?> {
        val attendance = attendanceCreationService.saveAttendance(attendanceRequestDTO)
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance)
    }

    @PostMapping("/save-rating")
    fun saveAttendanceRate(@RequestBody attendanceRequestDTO: AttendanceRequestDTO): ResponseEntity<AttendanceResponseDTO?> {
        val attendance = attendanceCreationService.saveAttendanceRate(attendanceRequestDTO)
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance)
    }

    @PostMapping("/get-by-user")
    fun getUserAttendanceList(@RequestBody userRequestDTO: UserRequestDTO): ResponseEntity<List<AttendanceResponseDTO>> {
        val attendances = attendanceQueryService.getUserAttendanceList(userRequestDTO)
        return ResponseEntity.ok(attendances)
    }

    @PostMapping("/get-by-lecture")
    fun getLectureAttendanceList(@RequestBody lectureDTO: LectureDTO): ResponseEntity<List<AttendanceResponseDTO>> {
        val attendances = attendanceQueryService.getLectureAttendanceList(lectureDTO)
        return ResponseEntity.ok(attendances)
    }

    @PostMapping("/get-attendance-without-rate")
    fun getUserAttendanceWithoutRateList(@RequestBody userRequestDTO: UserRequestDTO): ResponseEntity<List<AttendanceResponseDTO>>{
        val attendances = attendanceQueryService.getUserAttendanceWithoutRating(userRequestDTO)
        return ResponseEntity.ok(attendances)
    }

    @PostMapping("/delete")
    fun deleteAttendance(@RequestBody attendanceRequestDTO: AttendanceRequestDTO): ResponseEntity<Unit> {
        attendanceDeletionService.deleteAttendance(attendanceRequestDTO)
        return ResponseEntity.ok().build()
    }

    @PostMapping("/get-lecture-metrics")
    fun getLectureMetrics(@RequestBody lectureDTO: LectureDTO): ResponseEntity<LectureMetricsDTO> {
        val metrics = attendanceQueryService.getLectureMetrics(lectureDTO)
        return ResponseEntity.ok(metrics)
    }

    @PostMapping("/get-user-metrics")
    fun getUserMetrics(@RequestBody userRequestDTO: UserRequestDTO): ResponseEntity<UserAttendanceMetricsDTO> {
        val metrics = attendanceQueryService.getUserAttendanceMetrics(userRequestDTO)
        return ResponseEntity.ok(metrics)
    }

}