import kotlinx.coroutines.*
import Pr12.*


suspend fun main(){
    try{
        var sq1: Pr12 = Pr12()
        var K = sq1.Input()
        GlobalScope.launch {
            for (i in 1..K)
            {
                println("$i раз")
                sq1.Square()
            }
        }
        runBlocking { delay(10000L) }

    }
    catch (e:Exception){
        println("Неверный формат")
    }
}

