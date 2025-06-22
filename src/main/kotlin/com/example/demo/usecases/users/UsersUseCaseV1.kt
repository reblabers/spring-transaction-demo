package com.example.demo.usecases.users

import com.example.demo.controllers.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserTransactionalRepository
import com.example.demo.platforms.v1.ExecutionContextV1
import org.springframework.stereotype.Component

@Component
class UsersUseCaseV1(
    private val userRepository: UserTransactionalRepository,
    private val executionContext: ExecutionContextV1
) {
    fun getUsers(): List<UserResponse> = executionContext.execute {
        val users = withTransaction {
            userRepository.findAll(transaction())
        }
        users.map { user ->
            convertToUserResponse(user)
        }
    }

    fun getUserById(id: UserId): UserResponse? = executionContext.execute {
        val user = withTransaction {
            userRepository.findById(id, transaction())
        }
        user?.let { convertToUserResponse(it) }
    }

    private fun convertToUserResponse(user: User): UserResponse {
        return UserResponse(
            id = user.id.value,
            name = user.name,
            email = user.email
        )
    }
}
