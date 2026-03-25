package client

import api.SpaceXApiImpl

object SpaceXClient : SpacexClientBase {

    private val api = SpaceXApiImpl()

    override suspend fun getAboutSpaceX() = api.getAboutSpaceX()
}