package api

import model.AboutSpaceX
import model.Capsule

interface SpaceXApi {

    suspend fun getAboutSpaceX(): AboutSpaceX
    suspend fun getCapsules(): List<Capsule>
    suspend fun getCapsule(id: String): Capsule
}