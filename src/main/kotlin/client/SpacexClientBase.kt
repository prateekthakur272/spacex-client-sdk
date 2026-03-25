package client

import model.AboutSpaceX

interface SpacexClientBase {
    suspend fun getAboutSpaceX(): AboutSpaceX
}