package com.tcc.meja_back.lectures

import com.google.cloud.firestore.Firestore
import com.tcc.meja_back.exceptions.ResourceNotFoundException
import java.time.LocalDate
import java.time.ZoneId
import java.util.Date
import org.springframework.stereotype.Repository

@Repository
class LectureRepository(private val firestore: Firestore) {
    private val collection = "lectures"

    fun saveLecture(lectureEntity: LectureEntity) {
        try {
            firestore.collection(collection).document(lectureEntity.lectureId!!).set(lectureEntity)
        } catch (e: Exception) {
            println("Erro ao salvar no Firestore: ${e.message}")
        }
    }

    fun findLectureById(id: String): LectureEntity? {
        return try {
            val document = firestore.collection(collection).document(id).get().get()
            document.toObject(LectureEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar palestra por ID: ${e.message}")
            null
        }
    }

    fun findLectureByName(name: String): LectureEntity? {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("name", name).get().get()
            query.documents.firstOrNull()?.toObject(LectureEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar palestra por nome: ${e.message}")
            null
        }
    }

    fun findBySpeakerId(speakerId: String): List<LectureEntity> {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("speakerId", speakerId).get().get()
            query.documents.mapNotNull { it.toObject(LectureEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar palestras por ID do palestrante: ${e.message}")
            emptyList()
        }
    }

    fun findByDateGreaterThanEqual(date: LocalDate): List<LectureEntity> {
        return try {
            val dateToCompare: Date = Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant())
            val query = firestore.collection(collection)
                .whereGreaterThanOrEqualTo("date", dateToCompare).get().get()
            query.documents.mapNotNull { it.toObject(LectureEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar palestras a partir da data: ${e.message}")
            emptyList()
        }
    }

    fun findAllLectures(): List<LectureEntity> {
        return try {
            val query = firestore.collection(collection).get().get()
            query.documents.mapNotNull { it.toObject(LectureEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar todas as palestras: ${e.message}")
            emptyList()
        }
    }

    fun deleteLectureById(id: String) {
        try {
            firestore.collection(collection).document(id).delete()
        } catch (e: Exception) {
            println("Erro ao deletar palestra por ID: ${e.message}")
        }
    }

    fun countLecturesBetweenDates(startDate: Date, endDate: Date): Int {
        return try {
            val query = firestore.collection(collection)
                .whereGreaterThanOrEqualTo("date", startDate)
                .whereLessThanOrEqualTo("date", endDate)
                .get()
                .get()
            query.size()
        } catch (e: Exception) {
            throw Exception("countLecturesBetweenDates")
            0
        }
    }
}
