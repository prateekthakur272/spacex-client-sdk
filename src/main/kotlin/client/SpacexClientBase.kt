package client

import model.AboutSpaceX
import model.Capsule
import model.Core
import model.Crew

interface SpacexClientBase {
    suspend fun getAboutSpaceX(): AboutSpaceX
    suspend fun getCapsules(): List<Capsule>
    suspend fun getCapsule(id: String): Capsule
    suspend fun getCores(): List<Core>
    suspend fun getCore(id: String): Core
    suspend fun getCrew(): List<Crew>
    suspend fun getCrew(id: String): Crew
}