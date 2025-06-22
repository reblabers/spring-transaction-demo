package com.example.demo.domains.version

import com.example.demo.platforms.NonTransactionalRepository

/**
 * VersionRepository - トランザクションを張らないRepository
 * NonTransactionalRepositoryを継承
 */
interface VersionRepository : NonTransactionalRepository {
    fun getVersion(): Version
}
