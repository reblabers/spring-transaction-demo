package com.example.demo.repositories.users

import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserRepository
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryImpl : UserRepository {
    override fun findAll(): List<User> {
        // DBアクセスを想定した固定値を返す
        return listOf(
            User(UserId(1L), "田中太郎", "tanaka@example.com"),
            User(UserId(2L), "佐藤花子", "sato@example.com"),
            User(UserId(3L), "鈴木一郎", "suzuki@example.com")
        )
    }

    override fun findById(id: UserId): User? {
        // DBアクセスを想定した固定値を返す
        return when (id.value) {
            1L -> User(UserId(1L), "田中太郎", "tanaka@example.com")
            2L -> User(UserId(2L), "佐藤花子", "sato@example.com")
            3L -> User(UserId(3L), "鈴木一郎", "suzuki@example.com")
            else -> null
        }
    }
}