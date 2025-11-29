package com.example.demo.api.users

data class UserResponse(
    val id: Long,
    val name: String,
    val email: String
) {
    companion object
}
