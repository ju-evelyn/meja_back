package com.tcc.meja_back.users.repository

import com.google.cloud.firestore.Firestore
import com.tcc.meja_back.users.entity.UserEntity
import org.springframework.stereotype.Repository

@Repository
class UserRepository(private val firestore: Firestore) {
    private val collection = "users"

    fun saveUser(userEntity: UserEntity) {
        try {
            firestore.collection(collection).document(userEntity.userId!!).set(userEntity).get()
        } catch (e: Exception) {
            println("Erro ao salvar usuário no Firestore: ${e.message}")
        }
    }

    fun findUserByEmail(email: String): UserEntity? {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("email", email).get().get()
            query.documents.firstOrNull()?.toObject(UserEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar usuário por email: ${e.message}")
            null
        }
    }

    fun findUserByCpfRg(cpfRg: String): UserEntity? {
        return try {
            val query = firestore.collection(collection)
                .whereEqualTo("cpfRg", cpfRg).get().get()
            query.documents.firstOrNull()?.toObject(UserEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar usuário por CPF/RG: ${e.message}")
            null
        }
    }

    fun findUserById(id: String): UserEntity? {
        return try {
            val document = firestore.collection(collection).document(id).get().get()
            document.toObject(UserEntity::class.java)
        } catch (e: Exception) {
            println("Erro ao buscar usuário por ID: ${e.message}")
            null
        }
    }

    fun findAllUsers(): List<UserEntity> {
        return try {
            val query = firestore.collection(collection).get().get()
            query.documents.mapNotNull { it.toObject(UserEntity::class.java) }
        } catch (e: Exception) {
            println("Erro ao buscar todos os usuários: ${e.message}")
            emptyList()
        }
    }

    fun deleteUserById(id: String) {
        try {
            firestore.collection(collection).document(id).delete()
        } catch (e: Exception) {
            println("Erro ao deletar usuário por ID: ${e.message}")
        }
    }
}
