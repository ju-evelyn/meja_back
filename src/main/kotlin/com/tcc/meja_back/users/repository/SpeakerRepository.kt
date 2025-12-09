package com.tcc.meja_back.users.repository

import com.google.cloud.firestore.Firestore
import com.tcc.meja_back.users.entity.SpeakerEntity
import org.springframework.stereotype.Repository

@Repository
class SpeakerRepository(private val firestore: Firestore) {
    private val collection = "speakers"

    fun saveSpeaker(speakerEntity: SpeakerEntity) {
        try {
            firestore.collection(collection).document(speakerEntity.speakerId!!).set(speakerEntity).get()
        } catch (e: Exception) {
            println("Erro ao salvar palestrante no Firestore: ${e.message}")
        }
    }

    fun findSpeakerById(id: String): SpeakerEntity? {
        return try {
            val document = firestore.collection(collection).document(id).get().get()
            document.toObject(SpeakerEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar palestrante por ID: ${e.message}")
            null
        }
    }

    fun findAllSpeakers(): List<SpeakerEntity> {
        return try {
            val query = firestore.collection(collection).get().get()
            query.documents.mapNotNull { it.toObject(SpeakerEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar todos os palestrantes: ${e.message}")
            emptyList()
        }
    }

    fun deleteSpeakerById(id: String) {
        try {
            firestore.collection(collection).document(id).delete()
        } catch (e: Exception) {
            println("Erro ao deletar palestrante por ID: ${e.message}")
        }
    }

    fun deleteSpeakerByUserId(userId: String) {
        try {
            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId).get().get()
            query.documents.forEach { it.reference.delete() }
        } catch (e: Exception) {
            println("Erro ao deletar palestrante por ID de usuário: ${e.message}")
        }
    }
}
