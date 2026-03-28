package api

import config.Config
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import model.AboutSpaceX
import model.Capsule
import model.Core
import model.Crew
import model.Dragon
import network.SpaceXHttpClient

class SpaceXApiImpl : SpaceXApi {

    private val client = SpaceXHttpClient.client

    override suspend fun getAboutSpaceX(): AboutSpaceX {
        return client.get {
            url { path(Config.API_V4, "company") }
        }.body()
    }

    override suspend fun getCapsules(): List<Capsule> {
        return client.get {
            url { path(Config.API_V4, "capsules") }
        }.body()
    }

    override suspend fun getCapsule(id: String): Capsule {
        return client.get {
            url { path(Config.API_V4, "capsules", id) }
        }.body()
    }

    override suspend fun getCores(): List<Core> {
        return client.get {
            url { path(Config.API_V4, "cores") }
        }.body()
    }

    override suspend fun getCore(id: String): Core {
        return client.get {
            url { path(Config.API_V4, "cores", id) }
        }.body()
    }

    override suspend fun getCrew(): List<Crew> {
        return client.get {
            url { path(Config.API_V4, "crew") }
        }.body()
    }

    override suspend fun getCrew(id: String): Crew {
        return client.get {
            url { path(Config.API_V4, "crew", id) }
        }.body()
    }

    override suspend fun getDragons(): List<Dragon> {
        return client.get {
            url { path(Config.API_V4, "dragons") }
        }.body()
    }

    override suspend fun getDragon(id: String): Dragon {
        return client.get {
            url { path(Config.API_V4, "dragons", id) }
        }.body()
    }
}