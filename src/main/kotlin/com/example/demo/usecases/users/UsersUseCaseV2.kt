package com.example.demo.usecases.users

import com.example.demo.controllers.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserRepository
import com.example.demo.platforms.v2.ExecutionContextV2
import com.example.demo.platforms.v2.repository
import org.springframework.stereotype.Component

@Component
class UsersUseCaseV2(
    private val executionContext: ExecutionContextV2
) {
    
    fun getUsers(): List<UserResponse> = executionContext.execute {
        withTransaction {
            val users = repository<UserRepository>().findAll()
            users.map { convertToUserResponse(it) }
        }
    }
    
    fun getUserById(id: UserId): UserResponse? = executionContext.execute {
        withTransaction {
            val user = repository<UserRepository>().findById(id)
            user?.let { convertToUserResponse(it) }
        }
    }

    private fun convertToUserResponse(user: User): UserResponse {
        return UserResponse(
            id = user.id.value,
            name = user.name,
            email = user.email
        )
    }
}
