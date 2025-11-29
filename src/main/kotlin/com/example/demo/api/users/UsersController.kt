package com.example.demo.api.users

import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.exceptions.RaiseNotFoundUserException
import com.example.demo.repositories.users.UserRepositoryInMemory
import com.example.demo.usecases.users.createUser
import com.example.demo.usecases.users.getAllUsers
import com.example.demo.usecases.users.getUser
import com.example.demo.usecases.users.updateUser
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

data class UserForm(val name: String, val email: String)

@RestController
@RequestMapping
class UsersControllerV1 {
    @GetMapping("/users")
    fun getAllApi(): ResponseEntity<List<UserResponse>> {
        val response = context(UserRepositoryInMemory) {
            getAllUsers()
        }
        return ResponseEntity.ok(response)
    }

    @GetMapping("/users/{id}")
    fun getApi(@PathVariable id: Long): ResponseEntity<UserResponse?> {
        val userId = UserId(id)
        val response = context(UserRepositoryInMemory) {
            getUser(userId)
        }
        return if (response != null) {
            ResponseEntity.ok(response)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping("/users")
    fun postApi(@RequestBody form: UserForm): ResponseEntity<UserResponse?> {
        val response = context(UserRepositoryInMemory) {
            createUser(name = form.name, email = form.email)
        }
        return ResponseEntity.ok(response)
    }

    @PatchMapping("/users/{id}")
    fun patchApi(@PathVariable id: Long, @RequestBody form: UserForm): ResponseEntity<UserResponse?> {
        val userId = UserId(id)
        val response = context(UserRepositoryInMemory, RaiseNotFoundUserException) {
            updateUser(userId, name = form.name, email = form.email)
        }
        return ResponseEntity.ok(response)
    }
}
