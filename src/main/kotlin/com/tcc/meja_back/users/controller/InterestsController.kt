package com.tcc.meja_back.users.controller

import com.tcc.meja_back.users.entity.InterestEntity
import com.tcc.meja_back.users.service.IInterestService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/interests")
class InterestsController(private val interestService: IInterestService) {

    @PostMapping
    fun saveInterest(@RequestBody interestEntity: InterestEntity): ResponseEntity<InterestEntity> {
        val interest = interestService.saveInterest(interestEntity)
        return ResponseEntity.status(HttpStatus.CREATED).body(interest)
    }

    @PostMapping("/get")
    fun getInterestByName(@RequestBody interestEntity: InterestEntity): ResponseEntity<InterestEntity?> {
        val interest = interestService.getInterest(interestEntity)
        return if (interest != null) {
            ResponseEntity.ok(interest)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(null)
        }
    }

    @GetMapping("/all")
    fun getAllInterests(): ResponseEntity<List<InterestEntity>?> {
        return ResponseEntity.ok(interestService.getAllInterests())
    }

    @DeleteMapping("/delete")
    fun deleteInterest(@RequestBody interestEntity: InterestEntity): ResponseEntity<Unit> {
        return ResponseEntity.ok(interestService.deleteInterest(interestEntity))
    }
}