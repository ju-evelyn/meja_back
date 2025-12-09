package com.tcc.meja_back.users.repository

import com.google.cloud.firestore.Firestore
import com.tcc.meja_back.users.entity.VolunteerEntity
import org.springframework.stereotype.Repository

@Repository
class VolunteerRepository(private val firestore: Firestore) {
    private val collection = "volunteers"

    fun saveVolunteer(volunteerEntity: VolunteerEntity) {
        try {
            firestore.collection(collection).document(volunteerEntity.volunteerId!!).set(volunteerEntity)
        } catch (e: Exception) {
            println("Erro ao salvar voluntário no Firestore: ${e.message}")
        }
    }

    fun findVolunteerById(id: String): VolunteerEntity? {
        return try {
            val document = firestore.collection(collection).document(id).get().get()
            document.toObject(VolunteerEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar voluntário por ID: ${e.message}")
            null
        }
    }

    fun findAllVolunteers(): List<VolunteerEntity> {
        return try {
            val query = firestore.collection(collection).get().get()
            query.documents.mapNotNull { it.toObject(VolunteerEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar todos os voluntários: ${e.message}")
            emptyList()
        }
    }

    fun deleteVolunteerById(id: String) {
        try {
            firestore.collection(collection).document(id).delete()
        } catch (e: Exception) {
            println("Erro ao deletar voluntário por ID: ${e.message}")
        }
    }

    fun deleteVolunteerByUserId(userId: String) {
        try {
            val query = firestore.collection(collection)
                .whereEqualTo("userId", userId).get().get()
            query.documents.forEach { it.reference.delete() }
        } catch (e: Exception) {
            println("Erro ao deletar voluntário por ID de usuário: ${e.message}")
        }
    }
}
