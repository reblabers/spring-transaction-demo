package com.example.demo.usecases.users

import com.example.demo.api.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserRepository
import com.example.demo.domains.users.create

context(_: UserRepository)
fun createUser(name: String, email: String): UserResponse {
    val user = User.create(name, email)
    return toUserResponse(user)
}
