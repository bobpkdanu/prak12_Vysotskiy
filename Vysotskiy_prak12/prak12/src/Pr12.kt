import kotlinx.coroutines.*

class Pr12 {
    fun Input():Int{
        println("Введите количество повторов")
        val n = readln()!!.toInt()
        if (n>0)
        {
            return n
        }
        else
        {
            println("Количество повторов должно быть больше 0")
            return 1
        }

    }
    fun Square(){
        try{
            println("Выберите фигуру у которой хотите вычислить площадь \n1.Прямоугольный треугольник\n2.Квадрат\n3.Круг\n4.Прямоугольник")
            var v = readln()!!.toInt()
            if (v == 1){
                println("Введите первый катет")
                val a = readln()!!.toInt()
                println("Введите второй катет")
                val b = readln()!!.toInt()
                if(a <= 0 || b <= 0){
                    println("Неверное число")
                    return
                }
                val answ1 = (a*b)/2
                println("Площадь $answ1")
            }
            else if (v == 2){
                println("Введите сторону квадрата")
                val a = readln()!!.toInt()
                if(a <= 0){
                    println("Неверное число")
                    return
                }
                val answ1 = a*a
                println("Площадь $answ1")
            }
            else if (v == 3){
                println("Введите радиус круга")
                val a = readln()!!.toInt()
                if(a <= 0){
                    println("Неверное число")
                    return
                }
                val answ1 = 3.14 * (a*a)
                println("Площадь $answ1")
            }
            else if (v == 4){
                println("Введите первую сторону прямоугольника")
                val a = readln()!!.toInt()
                println("Введите первую сторону прямоугольника")
                val b = readln()!!.toInt()
                if(a <= 0 || b <= 0){
                    println("Неверное число")
                    return
                }
                val answ1 = a*b
                println("Площадь $answ1")
            }
            else {
                println("Не знаю")
            }
        }
        catch(e:NumberFormatException){
            println("Неверный формат данных")
        }
    }
}
