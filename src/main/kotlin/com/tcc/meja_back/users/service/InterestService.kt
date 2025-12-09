package com.tcc.meja_back.users.service

import com.tcc.meja_back.exceptions.ResourceNotFoundException
import com.tcc.meja_back.users.entity.InterestEntity
import com.tcc.meja_back.users.repository.InterestRepository
import java.util.UUID
import org.springframework.stereotype.Service

@Service
class InterestService(private val interestRepository: InterestRepository) : IInterestService {

    override fun saveInterest(interestEntity: InterestEntity): InterestEntity {
        val existingInterest = interestEntity.id?.let { interestRepository.findInterestById(it) }
            ?: interestEntity.name?.let { interestRepository.findInterestByName(it) }
        if (existingInterest != null) {
            throw IllegalArgumentException("Interest already exists")
        }
        val newInterest = InterestEntity(id = UUID.randomUUID().toString(), name = interestEntity.name)
        interestRepository.saveInterest(newInterest)
        return newInterest
    }

    override fun getInterest(interestEntity: InterestEntity): InterestEntity? {
        val interestFound = interestEntity.id?.let { interestRepository.findInterestById(it) }
            ?: interestEntity.name?.let { interestRepository.findInterestByName(it) }
            ?: throw ResourceNotFoundException("Interest not found for search: $interestEntity")
        return interestFound
    }

    override fun getAllInterests(): List<InterestEntity> {
        val interestEntities = interestRepository.findAllInterests()
        return interestEntities
    }

    override fun deleteInterest(interestEntity: InterestEntity) {
        interestRepository.deleteInterestById(interestEntity.id!!)
    }
}