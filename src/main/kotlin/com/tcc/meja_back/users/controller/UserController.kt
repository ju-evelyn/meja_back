package com.tcc.meja_back.users.controller

import com.tcc.meja_back.users.dto.request.UserRequestDTO
import com.tcc.meja_back.users.dto.response.UserResponseDTO
import com.tcc.meja_back.users.service.IUserService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(private val userService: IUserService) {

    @PostMapping
    fun saveUser(@RequestBody userRequestDTO: UserRequestDTO): ResponseEntity<UserResponseDTO> {
        return try {
            val user = userService.saveUser(userRequestDTO)
            ResponseEntity.status(HttpStatus.CREATED).body(user)
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }

    @PostMapping("/get")
    fun getUser(@RequestBody userRequestDTO: UserRequestDTO): ResponseEntity<UserResponseDTO?> {
        val user = userService.getUser(userRequestDTO)
        return if (user != null) {
            ResponseEntity.ok(user)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(null)
        }
    }

    @GetMapping("/all")
    fun getAllUsers(): ResponseEntity<List<UserResponseDTO>?> {
        val users = userService.getAllUsers()
        return ResponseEntity.ok(users)
    }

    @DeleteMapping("/delete")
    fun deleteUser(@RequestBody userRequestDTO: UserRequestDTO): ResponseEntity<Unit> {
        return try {
            userService.deleteUser(userRequestDTO)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }
}