package com.example.demo.platforms.v2

import com.example.demo.platforms.NonTransactionalRepository
import com.example.demo.platforms.TransactionalRepository
import kotlin.reflect.KClass

/**
 * テスト用のExecutionContextV2実装
 * ExecutionContextV2Impl.ktと同様に1つのクラスで複数のインターフェースを実装
 * コンストラクタ経由でRepositoryモックを受け取る
 */
class TestExecutionContextV2 private constructor(
    private val transactionalRepositories: List<TransactionalRepository>,
    private val nonTransactionalRepositories: List<NonTransactionalRepository>
) : ExecutionContextV2, NonTransactionalScope, TransactionalScope {
    
    override fun <R> execute(block: NonTransactionalScope.() -> R): R {
        return this.block()
    }
    
    override fun <R> withTransaction(block: TransactionalScope.() -> R): R {
        return this.block()
    }
    
    override fun <T : NonTransactionalRepository> repository(repositoryClass: KClass<T>): T {
        return nonTransactionalRepositories.filterIsInstance(repositoryClass.java).single()
    }
    
    override fun <T : NonTransactionalRepository, R> repository(repositoryClass: KClass<T>, block: (T) -> R): R {
        return block(repository(repositoryClass))
    }
    
    override fun <T : TransactionalRepository> repository(repositoryClass: KClass<T>): T {
        return transactionalRepositories.filterIsInstance(repositoryClass.java).single()
    }
    
    override fun <T : TransactionalRepository, R> repository2(repositoryClass: KClass<T>, block: (T) -> R): R {
        return block(repository(repositoryClass))
    }
    
    companion object {
        /**
         * TransactionalRepositoryのみを指定するファクトリーメソッド
         */
        fun ofTransactional(vararg transactionalRepositories: TransactionalRepository): TestExecutionContextV2 {
            return of(
                transactionalRepositories = transactionalRepositories.toList(),
                nonTransactionalRepositories = emptyList()
            )
        }
        
        /**
         * NonTransactionalRepositoryのみを指定するファクトリーメソッド
         */
        fun ofNonTransactional(vararg nonTransactionalRepositories: NonTransactionalRepository): TestExecutionContextV2 {
            return of(
                transactionalRepositories = emptyList(),
                nonTransactionalRepositories = nonTransactionalRepositories.toList()
            )
        }
        
        /**
         * TransactionalRepositoryとNonTransactionalRepositoryを両方指定するファクトリーメソッド
         */
        fun of(
            transactionalRepositories: List<TransactionalRepository>,
            nonTransactionalRepositories: List<NonTransactionalRepository>
        ): TestExecutionContextV2 {
            return TestExecutionContextV2(
                transactionalRepositories = transactionalRepositories,
                nonTransactionalRepositories = nonTransactionalRepositories
            )
        }
    }
}
