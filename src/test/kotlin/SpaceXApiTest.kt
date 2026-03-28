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

    @Test
    fun `Get All Capsules`() = runBlocking {
        val capsules = api.getCapsules()
        for (capsule in capsules) {
            println(capsule)
        }
    }

    @Test
    fun `Get Capsule By Id`() = runBlocking {
        val capsule = api.getCapsule("5e9e2c5cf3591869b63b2670")
        println(capsule)
    }

    @Test
    fun `Get All Cores`() = runBlocking {
        val cores = api.getCores()
        for (core in cores) {
            println(core)
        }
    }

    @Test
    fun `Get All Core By Id`() = runBlocking {
        val cores = api.getCore("5e9e28a2f359187f273b2642")
        println(cores)
    }

    @Test
    fun `Get All Crews`() = runBlocking {
        val crew = api.getCrew()
        for (crew in crew) {
            println(crew)
        }
    }

    @Test
    fun `Get All Crew Id`() = runBlocking {
        val crew = api.getCrew("5f7f158bbf32c864a529b23f")
        println(crew)
    }

    @Test
    fun `Get Dragons`() = runBlocking {
        val dragons = api.getDragons()
        for (dragon in dragons) {
            println(dragon)
        }
    }

    @Test
    fun `Get Dragon By Id`() = runBlocking {
        val dragon = api.getDragon("5e9d058859b1ffd8e2ad5f90")
        println(dragon)
    }
}