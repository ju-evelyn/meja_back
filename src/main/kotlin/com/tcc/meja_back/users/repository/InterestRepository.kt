package com.tcc.meja_back.users.repository

import com.google.cloud.firestore.Firestore
import com.tcc.meja_back.users.entity.InterestEntity
import org.springframework.stereotype.Repository

@Repository
class InterestRepository(private val firestore: Firestore) {
    private val collection = "interests"

    fun saveInterest(interestEntity: InterestEntity) {
        try {
            firestore.collection(collection).document(interestEntity.id!!).set(interestEntity).get()
        } catch (e: Exception) {
            println("Erro ao salvar interesse no Firestore: ${e.message}")
        }
    }

    fun findInterestByName(name: String): InterestEntity? {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("name", name).get().get()
            query.documents.firstOrNull()?.toObject(InterestEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar interesse por nome: ${e.message}")
            null
        }
    }

    fun findInterestById(id: String): InterestEntity? {
        return try {
            val document = firestore.collection(collection).document(id).get().get()
            document.toObject(InterestEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar interesse por ID: ${e.message}")
            null
        }
    }

    fun findAllInterests(): List<InterestEntity> {
        return try {
            val query = firestore.collection(collection).get().get()
            query.documents.mapNotNull { it.toObject(InterestEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar todos os interesses: ${e.message}")
            emptyList()
        }
    }

    fun deleteInterestById(id: String) {
        try {
            firestore.collection(collection).document(id).delete()
        } catch (e: Exception) {
            println("Erro ao deletar interesse por ID: ${e.message}")
        }
    }
}
