package com.example.demo.usecases.users

import com.example.demo.api.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserRepository
import com.example.demo.domains.users.findAll

context(_: UserRepository)
fun getAllUsers(): List<UserResponse> {
    val users = User.findAll()
    return users.map { toUserResponse(it) }
}
