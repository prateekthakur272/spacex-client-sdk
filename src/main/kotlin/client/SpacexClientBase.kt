package client

import model.AboutSpaceX
import model.Capsule

interface SpacexClientBase {
    suspend fun getAboutSpaceX(): AboutSpaceX
    suspend fun getCapsules(): List<Capsule>
    suspend fun getCapsule(id: String): Capsule
}