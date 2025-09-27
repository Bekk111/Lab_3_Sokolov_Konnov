fun main() {
    var level = 0
    println("Wellcum to the club buddy!")
    while (level < 5) {
        println("\n Вы на уровне $level")
        println("Выберите действие [1] Вперед | [2] Осмотреться | [0] Сдаться")
        var input = readLine()
        when (input) {
            "1" -> {
                level++
                println("Вы переходите на уровень $level")
            }

            "2" -> {
                println("ВЫ осматриваетесь. Кто-то в темноте явно хочет взять вас за жопу ")
                continue
            }

            "0" -> {
                println("Dungeon Master добрался до вас. Игра окончена")
                break
            }

            else -> {
                println("Чо ты пишешь, давай по новой")
                continue
            }


        }
        if (level == 5)
            println("Вы сбежали с Dungeon, ваша жопа свободна")
    }
}
