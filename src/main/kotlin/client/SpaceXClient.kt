package client

import api.SpaceXApiImpl
import model.Capsule

object SpaceXClient : SpacexClientBase {

    private val api = SpaceXApiImpl()

    override suspend fun getAboutSpaceX() = api.getAboutSpaceX()
    override suspend fun getCapsules() = api.getCapsules()
    override suspend fun getCapsule(id: String) = api.getCapsule(id)
}