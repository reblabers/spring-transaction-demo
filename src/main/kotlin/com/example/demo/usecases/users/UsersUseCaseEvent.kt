package com.example.demo.usecases.users

import com.example.demo.controllers.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserTransactionalRepository
import com.example.demo.platforms.v1.ExecutionContextV1
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Component

data class CreateUserEvent(val userId: UserId, val name: String)

@Component
class UsersUseCaseEvent(
    private val applicationEventPublisher: ApplicationEventPublisher,
) {
    fun createUser(): UserId {
        val userId = UserId(1L)
        applicationEventPublisher.publishEvent(CreateUserEvent(userId, "test"))
        return userId
    }
}
