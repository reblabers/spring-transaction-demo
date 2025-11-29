package com.example.demo.usecases.users

import com.example.demo.api.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserRepository
import com.example.demo.domains.users.findBy

context(_: UserRepository)
fun getUser(id: UserId): UserResponse? {
    val user = User.findBy(id)
    return user?.let { toUserResponse(it) }
}
