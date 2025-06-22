package com.example.demo.platforms.v2

import com.example.demo.platforms.TransactionalRepository
import com.example.demo.platforms.NonTransactionalRepository
import kotlin.reflect.KClass

/**
 * ExecutionContext - Repository統合版
 */
interface ExecutionContextV2 {
    // suspendは許容しない。DBトランザクションは多くの場合、マルチスレッドで壊れるため
    fun <R> execute(block: NonTransactionalScope.() -> R): R
}

/**
 * 非トランザクションスコープ
 * NonTransactionalRepositoryの取得が可能
 */
interface NonTransactionalScope {
    fun <R> withTransaction(block: TransactionalScope.() -> R): R
    fun <T : NonTransactionalRepository> repository(repositoryClass: KClass<T>): T
    fun <T : NonTransactionalRepository, R> repository(repositoryClass: KClass<T>, block: (T) -> R): R
}

/**
 * トランザクションスコープ
 * TransactionalRepositoryの取得のみ提供
 */
interface TransactionalScope {
    fun <T : TransactionalRepository> repository(repositoryClass: KClass<T>): T
    fun <T : TransactionalRepository, R> repository2(repositoryClass: KClass<T>, block: (T) -> R): R
}

/**
 * Repository取得のための拡張関数 - NonTransactionalScope用
 */
inline fun <reified T : NonTransactionalRepository> NonTransactionalScope.repository(): T {
    return repository(T::class)
}

/**
 * Repository取得のための拡張関数 - TransactionalScope用
 */
inline fun <reified T : TransactionalRepository> TransactionalScope.repository(): T {
    return repository(T::class)
}
