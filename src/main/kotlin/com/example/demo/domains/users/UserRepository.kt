package com.example.demo.domains.users

import com.example.demo.platforms.Transaction
import com.example.demo.platforms.TransactionalRepository
import org.springframework.stereotype.Component

// TransactionalRepository is for V2
interface UserRepository : TransactionalRepository {
    // ここにTransaction.Openedを追加できるが、UseCaseから直接transactionなしI/Fにアクセスされるリスクもある
    // fun findAll(transaction: Transaction.Opened) = findAll()

    fun findAll(): List<User>

    fun findById(id: UserId): User?
}

// for V1
@Component
class UserTransactionalRepository(private val userRepository: UserRepository) {
    fun findAll(transaction: Transaction.Opened) = userRepository.findAll()

    fun findById(id: UserId, transaction: Transaction.Opened) = userRepository.findById(id)
}
