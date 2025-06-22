package com.example.demo.repositories.version

import com.example.demo.domains.version.Version
import com.example.demo.domains.version.VersionRepository
import org.springframework.stereotype.Repository

@Repository
class VersionRepositoryImpl : VersionRepository {
    override fun getVersion(): Version {
        return Version(version = "1.0.0")
    }
} 