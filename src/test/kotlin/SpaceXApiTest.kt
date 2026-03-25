import api.SpaceXApi
import api.SpaceXApiImpl
import kotlinx.coroutines.runBlocking
import kotlin.test.Test

class SpaceXApiTest {

    private val api: SpaceXApi = SpaceXApiImpl()

    @Test
    fun `Get About SpaceX`() = runBlocking {
        val about = api.getAboutSpaceX()
        println(about)
    }
}