fun main() {
    val train = Train()

    while (true) {
        println("\nВыберите действие:")
        println("1 - Создать направление")
        println("2 - Продать билеты")
        println("3 - Сформировать поезд")
        println("4 - Отправить поезд")
        println("EXIT - Выход")
        print("Ваш выбор: ")

        val choice = readln()

        if (choice == "1") {
            train.createDirection()
            println("Создано направление: ${train.direction}")
        }
        else if (choice == "2") {
            train.sellTickets()
            println("Продано билетов: ${train.passengers}")
        }
        else if (choice == "3") {
            train.createTrain()
            println("Поезд сформирован: ${train.wagons.size} вагонов")
        }
        else if (choice == "4") {
            train.sendTrain()
            // Сбрасываем для нового поезда
            train.direction = ""
            train.passengers = 0
            train.wagons.clear()
        }
        else if (choice.uppercase() == "EXIT") {
            println("До свидания!")
            break
        }
        else {
            println("Ошибка! Введите 1, 2, 3, 4 или EXIT")
        }
    }
}