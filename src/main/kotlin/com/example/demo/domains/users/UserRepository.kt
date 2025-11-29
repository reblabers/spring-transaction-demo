package com.example.demo.domains.users

import com.example.demo.domains.users.exceptions.NotFoundUserException
import com.example.demo.platforms.Raise

interface UserRepository {
    fun findAll(): List<User>

    fun find(userId: UserId): User?

    fun create(name: String, email: String): User

    context(_: Raise<NotFoundUserException>)
    fun save(user: User)
}

context(userRepository: UserRepository, _: Raise<NotFoundUserException>)
fun User.save() {
    userRepository.save(this)
}

context(userRepository: UserRepository)
fun User.Companion.create(name: String, email: String): User {
    return userRepository.create(name, email)
}

context(userRepository: UserRepository)
fun User.Companion.findAll(): List<User> {
    return userRepository.findAll()
}

context(userRepository: UserRepository)
fun User.Companion.findBy(userId: UserId): User? {
    return userRepository.find(userId)
}
