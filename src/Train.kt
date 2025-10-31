import kotlin.random.Random
class Train {
    var direction: String = "" //направление
    var passengers: Int = 0 // пассажиры
    val wagons = mutableListOf<Wagon>() //список вагонов

    fun createDirection() {
        val cities = listOf(
            "Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", "Казань",
            "Нижний Новгород", "Челябинск", "Омск", "Самара", "Ростов-на-Дону",
            "Уфа", "Красноярск", "Воронеж", "Пермь", "Волгоград"
        )

        var city1 = cities.random()
        var city2 = cities.random()

        while (city2 == city1) {
            city2 = cities.random()
        }

        direction = "$city1 - $city2"
    }
    fun sellTickets() {
        passengers = Random.nextInt(5, 202) // продажа билетов, от 5 до 201 пассажиров
    }

    fun createTrain() {
        wagons.clear()
        var remainingPassengers = passengers //сколько не едет

        while (remainingPassengers > 0) { //пока есть пассажиры сажаем их в вагон
            val wagon = Wagon()
            wagon.createWagon()

            // Сажаем пассажиров в вагон
            if (remainingPassengers > wagon.capacity) {
                wagon.passengers = wagon.capacity
                remainingPassengers -= wagon.capacity
            } else {
                wagon.passengers = remainingPassengers
                remainingPassengers = 0
            }

            wagons.add(wagon)
        }
    }

    fun sendTrain() {
        println("Поезд $direction отправлен!")
        println("Всего пассажиров: $passengers")
        println("Всего вагонов: ${wagons.size}")
        println("Информация о вагонах:")

        for (i in 0 until wagons.size) {
            println("${i + 1}. ${wagons[i].getInfo()}")
        }
    }
}
