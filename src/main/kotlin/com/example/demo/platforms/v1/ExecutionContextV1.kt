package com.example.demo.platforms.v1

import com.example.demo.platforms.Transaction

interface ExecutionContextV1 {
    // suspendは許容しない。DBトランザクションは多くの場合、マルチスレッドで壊れるため
    fun <R> execute(block: NonTransactionalContext.() -> R): R
}

interface NonTransactionalContext {
    fun <R> withTransaction(block: TransactionalContext.() -> R): R

    fun transaction() = Transaction.Closed
}

interface TransactionalContext {
    fun transaction() = Transaction.Opened
}
