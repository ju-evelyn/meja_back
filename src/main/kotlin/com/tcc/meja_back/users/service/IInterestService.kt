package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.entity.InterestEntity

interface IInterestService {

    fun saveInterest(interestEntity: InterestEntity): InterestEntity

    fun getInterest(interestEntity: InterestEntity): InterestEntity?

    fun getAllInterests(): List<InterestEntity>

    fun deleteInterest(interestEntity: InterestEntity)
}
