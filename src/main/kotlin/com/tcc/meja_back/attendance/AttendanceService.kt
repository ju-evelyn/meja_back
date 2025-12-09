package com.tcc.meja_back.attendance

import com.tcc.meja_back.exceptions.ResourceAlreadyExistsException
import com.tcc.meja_back.exceptions.ResourceNotFoundException
import com.tcc.meja_back.lectures.ILectureCreationService
import com.tcc.meja_back.lectures.ILectureQueryService
import com.tcc.meja_back.lectures.LectureDTO
import com.tcc.meja_back.users.dto.request.UserRequestDTO
import java.time.LocalDate
import java.time.ZoneId
import org.springframework.stereotype.Service

@Service
class AttendanceService(
    private val attendanceRepository: AttendanceRepository,
    private val attendanceConverter: AttendanceConverter,
    private val lectureService: ILectureQueryService,
    private val lectureCreationService: ILectureCreationService,
) : IAttendanceCreationService, IAttendanceQueryService, IAttendanceDeletionService {
    override fun saveAttendance(attendanceRequestDTO: AttendanceRequestDTO): AttendanceResponseDTO {
        if (attendanceRequestDTO.attendanceId == null) {
            val isAttendanceDateToday = attendanceRequestDTO.lecture?.let { verifyLectureDate(it) }
                ?: throw IllegalArgumentException("Lecture is a requested argument for attendance")
            val isAttendanceAlreadyCreated =
                attendanceRequestDTO.user?.let { verifyExistingAttendance(attendanceRequestDTO) }
                    ?: throw IllegalArgumentException("User is a requested argument for attendance")

            if (isAttendanceDateToday && isAttendanceAlreadyCreated) {
                val attendanceEntity = attendanceConverter.attendanceRequestToEntity(attendanceRequestDTO)
                attendanceRepository.saveAttendance(attendanceEntity)
                return attendanceConverter.attendanceEntityToResponse(attendanceEntity)
            } else throw IllegalArgumentException("Error registering attendance")

        } else throw ResourceAlreadyExistsException("Attendance already registered for user: ${attendanceRequestDTO.user?.name}, and lecture: ${attendanceRequestDTO.lecture?.name}")
    }

    override fun saveAttendanceRate(attendanceRequestDTO: AttendanceRequestDTO): AttendanceResponseDTO {
        val attendance = attendanceRequestDTO.attendanceId?.let { attendanceRepository.findAttendanceById(it) }
            ?: throw ResourceNotFoundException("Attendance not found")
        attendance.rate = attendanceRequestDTO.rate
        attendance.comment = attendanceRequestDTO.comment
        attendanceRepository.saveAttendance(attendance)
        attendance.lectureId?.let { updateLectureRatingAverage(it) }
        return attendanceConverter.attendanceEntityToResponse(attendance)
    }

    override fun getUserAttendanceList(userRequestDTO: UserRequestDTO): List<AttendanceResponseDTO> {
        val userAttendances = userRequestDTO.userId?.let { attendanceRepository.findAttendanceByUser(it) }
            ?: throw ResourceNotFoundException("User not found for request: $userRequestDTO")
        return userAttendances.map { attendanceConverter.attendanceEntityToResponse(it) }
    }

    override fun getLectureAttendanceList(lectureDTO: LectureDTO): List<AttendanceResponseDTO> {
        val lecturesAttendance = lectureDTO.lectureId?.let { attendanceRepository.findAttendanceByLecture(it) }
            ?: throw ResourceNotFoundException("Lecture not found for request: $lectureDTO")
        return lecturesAttendance.map { attendanceConverter.attendanceEntityToResponse(it) }
    }

    override fun getUserAttendanceWithoutRating(userRequestDTO: UserRequestDTO): List<AttendanceResponseDTO> {
        val userAttendances = userRequestDTO.userId?.let { attendanceRepository.findAttendanceByUserWithRatingNull(it) }
            ?: throw ResourceNotFoundException("User not found for request: $userRequestDTO")
        return userAttendances.map { attendanceConverter.attendanceEntityToResponse(it) }
    }

    override fun getLectureAttendanceWithRating(lectureDTO: LectureDTO): List<AttendanceResponseDTO> {
        val lecturesAttendance =
            lectureDTO.lectureId?.let { attendanceRepository.findAttendanceByLectureWithRatingNotNull(it) }
                ?: throw ResourceNotFoundException("Lecture not found for request: $lectureDTO")
        return lecturesAttendance.map { attendanceConverter.attendanceEntityToResponse(it) }
    }

    override fun getLectureMetrics(lectureDTO: LectureDTO): LectureMetricsDTO {
        val attendances = lectureDTO.lectureId?.let { attendanceRepository.findAttendanceByLecture(it) }
            ?: throw ResourceNotFoundException("Lecture not found for request: $lectureDTO")

        val totalCheckIn = attendances.size
        val ratings = attendances.mapNotNull { it.rate }
        val totalRatings = ratings.size
        val averageRating = if (totalRatings > 0) ratings.average() else 0.0

        val starCounts = (1..5).associateWith { star ->
            ratings.count { it == star }
        }

        return LectureMetricsDTO(
            totalCheckIn = totalCheckIn,
            totalRatings = totalRatings,
            averageRating = averageRating,
            starCounts = starCounts
        )
    }

    override fun getUserAttendanceMetrics(userRequestDTO: UserRequestDTO): UserAttendanceMetricsDTO {
        try {
            val userId = userRequestDTO.userId
                ?: throw ResourceNotFoundException("User not found for id")

            val today = LocalDate.now()

            // Definindo as datas limites
            val oneMonthAgo = today.minusMonths(1)
            val fourMonthsAgo = today.minusMonths(4)
            val startOfYear = today.withDayOfYear(1)

            // Total de palestras em cada período
            val totalLecturesInLastMonth = lectureService.getLecturesCountBetweenDates(oneMonthAgo, today)
            val totalLecturesInLastFourMonths = lectureService.getLecturesCountBetweenDates(fourMonthsAgo, today)
            val totalLecturesInYear = lectureService.getLecturesCountBetweenDates(startOfYear, today)

            // Presenças do usuário em cada período
            val userAttendancesInLastMonth = attendanceRepository.countUserAttendancesBetweenDates(userId, oneMonthAgo, today)
            val userAttendancesInLastFourMonths = attendanceRepository.countUserAttendancesBetweenDates(userId, fourMonthsAgo, today)
            val userAttendancesInYear = attendanceRepository.countUserAttendancesBetweenDates(userId, startOfYear, today)

            val totalAttendances = attendanceRepository.countUserAttendances(userId)
            val totalEvaluatedAttendances = attendanceRepository.countUserEvaluatedAttendances(userId)

            return UserAttendanceMetricsDTO(
                totalLecturesInLastMonth = totalLecturesInLastMonth,
                userAttendancesInLastMonth = userAttendancesInLastMonth,
                totalLecturesInLastFourMonths = totalLecturesInLastFourMonths,
                userAttendancesInLastFourMonths = userAttendancesInLastFourMonths,
                totalLecturesInYear = totalLecturesInYear,
                userAttendancesInYear = userAttendancesInYear,
                totalAttendances = totalAttendances,
                totalEvaluatedAttendances = totalEvaluatedAttendances,
            )
        } catch (e: Exception){
            throw Exception("getUserAttendanceMetrics, ${e.message}")
        }
    }

    override fun deleteAttendance(attendanceRequestDTO: AttendanceRequestDTO) {
        attendanceRequestDTO.attendanceId?.let { attendanceRepository.deleteAttendanceById(it) }
            ?: throw ResourceNotFoundException("Attendance not found for request: $attendanceRequestDTO")
    }

    private fun verifyLectureDate(lectureDTO: LectureDTO): Boolean {
        val lectureDate = lectureService.getLecture(lectureDTO)?.date
        val today = LocalDate.now(ZoneId.of("America/Sao_Paulo"))
        if (lectureDate?.year == today.year && lectureDate.month == today.month && lectureDate.dayOfMonth == today.dayOfMonth) {
            return true
        } else {
            throw IllegalArgumentException("Attendance not allowed for the date ${lectureDate?.dayOfMonth} and ${today.dayOfMonth}")
        }
    }

    private fun verifyExistingAttendance(attendanceRequestDTO: AttendanceRequestDTO): Boolean {
        val existingAttendance = attendanceRepository.findAttendanceByUserAndLecture(
            userId = attendanceRequestDTO.user?.userId!!,
            lectureId = attendanceRequestDTO.lecture?.lectureId!!
        )
        if (existingAttendance != null) {
            throw ResourceAlreadyExistsException("Presença já registrada para o usuário: ${attendanceRequestDTO.user.name} e palestra: ${attendanceRequestDTO.lecture.name}")
        } else return true
    }

    private fun updateLectureRatingAverage(lectureId: String) {
        val lecture = lectureService.getLecture(
            LectureDTO(
                lectureId = lectureId,
                speakerId = null,
                name = null,
                date = null,
                ratingAverage = null,
                qrCode = null
            )
        )
        val attendancesWithRating = lecture?.let { getLectureAttendanceWithRating(it) }
        val averageRating = attendancesWithRating?.mapNotNull { it.rate }?.average()?.toDouble()

        if (averageRating != null && lecture != null) {
            lecture.ratingAverage = averageRating
            lectureCreationService.saveLecture(lecture)
        } else {
            println("Nenhuma presença com avaliação encontrada para a palestra $lectureId.")
        }
    }
}