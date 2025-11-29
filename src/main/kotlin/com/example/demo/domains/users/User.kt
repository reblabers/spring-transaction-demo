package com.example.demo.domains.users

data class User(
    val id: UserId,
    val name: String,
    val email: String,
    internal val updatedCount: Int = 0,
) {
    companion object

    fun update(name: String, email: String): User {
        return User(id, name, email, updatedCount + 1)
    }
}
