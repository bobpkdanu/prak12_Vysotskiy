import kotlinx.coroutines.*

suspend fun main(){
    GlobalScope.launch {
        delay(1000)
        print("Александр")
    }
    print("Привет ")
    runBlocking {
        delay(2000)
    }
}

