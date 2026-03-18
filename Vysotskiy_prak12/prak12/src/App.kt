import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

class App {
    private fun username(): String {
        while (true) {
            print("Имя: ")
            val name = readln()
            if (name != "" && !name.any { it.isDigit() }) {
                return name
            }
            println("Имя не может содержать цифры или быть пустым")
        }
    }

    private fun number(prompt: String): Int {
        while (true) {
            print(prompt)
            val input = readln()
            try {
                val num = input.toInt()
                if (num > 0) return num
                println("Число должно быть больше 0")
            } catch (e: NumberFormatException) {
                println("Неверный формат данных")
            }
        }
    }

    private fun input(): MutableList<Polzovatel> {
        print("Организация: ")
        val org = readln()
        val count = number("Сколько участников? ")

        val users = mutableListOf<Polzovatel>()
        repeat(count) { i ->
            println("Участник ${i+1}")
            val name = username()
            val repos = number("Репозиториев: ")
            users.add(Polzovatel(name, repos))
        }
        return users
    }

    fun run() {
        val users = input()

        println("1. Блокировка, 2. Корутины")
        when (readln()) {
            "1" -> {
                println("Блокируем")
                val sort = users.map {
                    Thread.sleep(1000)
                    it
                }.sortedBy { it.repos }

                sort.forEachIndexed { i, u ->
                    println("${i+1}. ${u.name} - ${u.repos} реп")
                }
            }
            "2" -> runBlocking {
                println("Корутины")
                val sort = users.map {
                    async {
                        delay(1000)
                        it
                    }
                }.awaitAll().sortedBy { it.repos }

                sort.forEachIndexed { i, u ->
                    println("${i+1}. ${u.name} - ${u.repos} реп")
                }
            }
            else -> println("Неправильное число")
        }
    }
}