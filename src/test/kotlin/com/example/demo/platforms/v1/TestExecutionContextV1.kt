package com.example.demo.platforms.v1

import com.example.demo.platforms.Transaction

/**
 * テスト用のExecutionContextV1実装
 */
class TestExecutionContextV1 : ExecutionContextV1 {
    override fun <R> execute(block: NonTransactionalContext.() -> R): R {
        return TestNonTransactionalContext().block()
    }
}

/**
 * テスト用のNonTransactionalContext実装
 */
class TestNonTransactionalContext : NonTransactionalContext {
    override fun <R> withTransaction(block: TransactionalContext.() -> R): R {
        return TestTransactionalContext().block()
    }
}

/**
 * テスト用のTransactionalContext実装
 */
class TestTransactionalContext : TransactionalContext
