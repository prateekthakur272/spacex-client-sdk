package api

import model.AboutSpaceX

interface SpaceXApi {

    suspend fun getAboutSpaceX(): AboutSpaceX
}