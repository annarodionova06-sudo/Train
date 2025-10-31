import kotlin.random.Random
class Wagon {
    var capacity: Int = 0
    var passengers: Int = 0

    fun createWagon() {
        capacity = Random.nextInt(5, 26) // от 5 до 25 мест
    }

    fun getInfo(): String {
        return "Вагон(мест=$capacity, пассажиров=$passengers)"
    }
}