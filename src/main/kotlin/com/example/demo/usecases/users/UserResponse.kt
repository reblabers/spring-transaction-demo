package com.example.demo.usecases.users

import com.example.demo.api.users.UserResponse
import com.example.demo.domains.users.User

fun toUserResponse(user: User): UserResponse {
    return UserResponse(user.id.value, user.name, user.email)
}
