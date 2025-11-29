package com.example.demo.repositories.users

import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.exceptions.NotFoundUserException
import com.example.demo.platforms.Raise
import com.example.demo.domains.users.UserRepository

data class UserInMemory(
    val id: Long,
    val name: String,
    val email: String,
    val updatedCount: Int = 0,
)

object InMemoryState {
    var users = mutableListOf<UserInMemory>()
}

fun toUser(user: UserInMemory) = User(
    id = UserId(user.id),
    name = user.name,
    email = user.email,
    updatedCount = user.updatedCount
)

object UserRepositoryInMemory : UserRepository {
    override fun findAll(): List<User> {
        return InMemoryState.users.map { toUser(it) }
    }

    override fun find(userId: UserId): User? {
        val user = InMemoryState.users.find { it.id == userId.value }
        return user?.let { toUser(it) }
    }

    override fun create(name: String, email: String): User {
        val id = InMemoryState.users.maxOfOrNull { it.id }?.let { it + 1 } ?: 0
        val user = UserInMemory(id, name, email)
        InMemoryState.users.add(user)
        return toUser(user)
    }

    context(raiseNotFoundUser: Raise<NotFoundUserException>)
    override fun save(user: User) {
        val index = InMemoryState.users.indexOfFirst { it.id == user.id.value }
        if (index == -1) raiseNotFoundUser.raise(NotFoundUserException("User not found"))
        InMemoryState.users[index] = UserInMemory(user.id.value, user.name, user.email, user.updatedCount)
    }
}
