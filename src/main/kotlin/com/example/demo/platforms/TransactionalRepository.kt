package com.example.demo.platforms

/**
 * 全てのRepositoryが継承する基底インターフェース
 */
interface Repository

/**
 * トランザクション対応Repository
 */
interface TransactionalRepository : Repository

/**
 * 非トランザクション対応Repository
 */
interface NonTransactionalRepository : Repository