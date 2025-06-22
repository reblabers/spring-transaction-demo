package com.example.demo.platforms.v1

class ExecutionContextV1Impl : ExecutionContextV1 {
    override fun <R> execute(block: NonTransactionalContext.() -> R): R {
        return NonTransactionalContextV1Impl().block()
    }
}

class NonTransactionalContextV1Impl : NonTransactionalContext {
    override fun <R> withTransaction(block: TransactionalContext.() -> R): R {
        // Transactionを張る
        return TransactionalContextV1Impl().block()
    }
}

class TransactionalContextV1Impl : TransactionalContext
