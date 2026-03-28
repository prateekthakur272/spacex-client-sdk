package client

import api.SpaceXApiImpl

object SpaceXClient : SpacexClientBase {

    private val api = SpaceXApiImpl()

    override suspend fun getAboutSpaceX() = api.getAboutSpaceX()
    override suspend fun getCapsules() = api.getCapsules()
    override suspend fun getCapsule(id: String) = api.getCapsule(id)
    override suspend fun getCores() = api.getCores()
    override suspend fun getCore(id: String) = api.getCore(id)
    override suspend fun getCrew() = api.getCrew()
    override suspend fun getCrew(id: String) = api.getCrew(id)
    override suspend fun getDragons() = api.getDragons()
    override suspend fun getDragon(id: String) = api.getDragon(id)
}