package com.example.demo.platforms.v2

import com.example.demo.platforms.TransactionalRepository
import com.example.demo.platforms.NonTransactionalRepository
import org.springframework.context.ApplicationContext
import kotlin.reflect.KClass

class ExecutionContextV2Impl(
    private val applicationContext: ApplicationContext
) : ExecutionContextV2, NonTransactionalScope, TransactionalScope {
    override fun <R> execute(block: NonTransactionalScope.() -> R): R {
        return block()
    }

    override fun <R> withTransaction(block: TransactionalScope.() -> R): R {
        return block()
    }
    
    override fun <T : NonTransactionalRepository> repository(repositoryClass: KClass<T>): T {
        return applicationContext.getBean(repositoryClass.java)
    }
    
    override fun <T : NonTransactionalRepository, R> repository(repositoryClass: KClass<T>, block: (T) -> R): R {
        val repo = applicationContext.getBean(repositoryClass.java)
        return block(repo)
    }

    override fun <T : TransactionalRepository> repository(repositoryClass: KClass<T>): T {
        return applicationContext.getBean(repositoryClass.java)
    }

    override fun <T : TransactionalRepository, R> repository2(
        repositoryClass: KClass<T>,
        block: (T) -> R
    ): R {
        val repo = applicationContext.getBean(repositoryClass.java)
        return block(repo)
    }
}
