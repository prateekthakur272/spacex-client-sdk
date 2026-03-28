package client

import model.AboutSpaceX
import model.Capsule
import model.Core

interface SpacexClientBase {
    suspend fun getAboutSpaceX(): AboutSpaceX
    suspend fun getCapsules(): List<Capsule>
    suspend fun getCapsule(id: String): Capsule
    suspend fun getCores(): List<Core>
    suspend fun getCore(id: String): Core
}