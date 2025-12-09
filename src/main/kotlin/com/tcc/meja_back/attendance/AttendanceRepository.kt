package com.tcc.meja_back.attendance

import com.google.cloud.firestore.Firestore
import java.time.LocalDate
import java.time.ZoneId
import java.util.Date
import org.springframework.stereotype.Repository

@Repository
class AttendanceRepository(private val firestore: Firestore) {
    private val collection = "attendance"

    fun saveAttendance(attendanceEntity: AttendanceEntity) {
        try {
            firestore.collection(collection).document(attendanceEntity.attendanceId!!).set(attendanceEntity).get()
        } catch (e: Exception) {
            println("Erro ao salvar presença: ${e.message}")
        }
    }

    fun findAttendanceByUser(userId: String): List<AttendanceEntity> {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId).get().get()
            query.documents.mapNotNull { it.toObject(AttendanceEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar presenças do usuário: ${e.message}")
            emptyList()
        }
    }

    fun findAttendanceByLecture(lectureId: String): List<AttendanceEntity> {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("lectureId", lectureId).get().get()
            query.documents.mapNotNull { it.toObject(AttendanceEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar presenças da palestra: ${e.message}")
            emptyList()
        }
    }

    fun findAttendanceById(attendanceId: String): AttendanceEntity? {
        return try {
            val document = firestore.collection(collection).document(attendanceId).get().get()
            document.toObject(AttendanceEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar palestra por ID: ${e.message}")
            null
        }
    }

    fun findAttendanceByUserAndLecture(userId: String, lectureId: String): AttendanceEntity? {
        return try {
            val querySnapshot = firestore.collection(collection)
                .whereEqualTo("userId", userId)
                .whereEqualTo("lectureId", lectureId)
                .get().get()

            if (querySnapshot.isEmpty) null else querySnapshot.documents[0].toObject(AttendanceEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar presença: ${e.message}")
            null
        }
    }

    fun findAttendanceByLectureWithRatingNotNull(lectureId: String): List<AttendanceEntity> {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("lectureId", lectureId)
                .whereNotEqualTo("rate", null)
                .get().get()
            query.documents.mapNotNull { it.toObject(AttendanceEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar presenças da palestra: ${e.message}")
            emptyList()
        }
    }

    fun findAttendanceByUserWithRatingNull(userId: String): List<AttendanceEntity> {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId)
                .whereEqualTo("rate", null)
                .get().get()
            query.documents.mapNotNull { it.toObject(AttendanceEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar presenças de usuário: ${e.message}")
            emptyList()
        }
    }

    fun deleteAttendanceById(attendanceId: String) {
        try {
            firestore.collection(collection).document(attendanceId).delete()
        } catch (e: Exception) {
            println("Erro ao deletar presença: ${e.message}")
        }
    }

    fun countUserAttendancesBetweenDates(userId: String, startDate: LocalDate, endDate: LocalDate): Int {
        return try {
            val start = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant())
            val end = Date.from(endDate.atStartOfDay(ZoneId.systemDefault()).toInstant())

            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId)
                .whereGreaterThanOrEqualTo("creationDate", start)
                .whereLessThanOrEqualTo("creationDate", end)
                .get()
                .get()
            query.size()
        } catch (e: Exception) {
            println("Erro ao contar presenças do usuário entre datas: ${e.message}")
            0
        }
    }


    fun countUserAttendances(userId: String): Int {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId)
                .get()
                .get()
            query.size()
        } catch (e: Exception) {
            println("Erro ao contar presenças do usuário: ${e.message}")
            0
        }
    }

    fun countUserEvaluatedAttendances(userId: String): Int {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId)
                .whereNotEqualTo("rate", null)
                .get()
                .get()
            query.size()
        } catch (e: Exception) {
            println("Erro ao contar presenças avaliadas do usuário: ${e.message}")
            0
        }
    }
}