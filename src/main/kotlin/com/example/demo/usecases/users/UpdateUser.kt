package com.example.demo.usecases.users

import com.example.demo.api.users.UserResponse
import com.example.demo.domains.users.*
import com.example.demo.domains.users.exceptions.NotFoundUserException
import com.example.demo.platforms.Raise

context(_: UserRepository, raiseNotFoundUser: Raise<NotFoundUserException>)
fun updateUser(userId: UserId, name: String, email: String): UserResponse {
    val user = User.findBy(userId)
        ?: raiseNotFoundUser.raise(NotFoundUserException("User with id $userId not found"))
    val updatedUser = user.update(name, email)
    updatedUser.save()
    return toUserResponse(user)
}
