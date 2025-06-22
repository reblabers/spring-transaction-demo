package com.example.demo.controllers.users

import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.http.ResponseEntity
import com.example.demo.domains.users.UserId
import com.example.demo.usecases.users.UsersUseCaseV2

@RestController
@RequestMapping("/v2")
class UsersControllerV2(
    private val usersUseCase: UsersUseCaseV2
) {
    @GetMapping("/users")
    fun getUsers(): ResponseEntity<List<UserResponse>> {
        val result = usersUseCase.getUsers()
        return ResponseEntity.ok(result)
    }
    
    @GetMapping("/users/{id}")
    fun getUserById(@PathVariable id: Long): ResponseEntity<UserResponse?> {
        val userId = UserId(id)
        val result = usersUseCase.getUserById(userId)
        return if (result != null) {
            ResponseEntity.ok(result)
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
