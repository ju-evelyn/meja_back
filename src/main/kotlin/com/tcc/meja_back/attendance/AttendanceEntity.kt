package com.tcc.meja_back.attendance

import com.google.cloud.firestore.annotation.DocumentId
import java.time.Instant

data class AttendanceEntity(
    @DocumentId
    val attendanceId: String? = null,
    val lectureId: String? = null,
    val lectureName: String? = null,
    val userId: String? = null,
    val userName: String? = null,
    val creationDate: Instant? = null,
    var rate: Int? = null,
    var comment: String? = null,
)
data class LectureMetricsDTO(
    val totalCheckIn: Int,
    val totalRatings: Int,
    val averageRating: Double,
    val starCounts: Map<Int, Int>
)

data class UserAttendanceMetricsDTO(
    val totalLecturesInLastMonth: Int,
    val userAttendancesInLastMonth: Int,
    val totalLecturesInLastFourMonths: Int,
    val userAttendancesInLastFourMonths: Int,
    val totalLecturesInYear: Int,
    val userAttendancesInYear: Int,
    val totalAttendances: Int,
    val totalEvaluatedAttendances: Int
)