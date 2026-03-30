open class PhoneCall(val number: String, val date: String, val duration: Int)

class LocalCall(number: String, date: String, duration: Int) : PhoneCall(number, date, duration)

class LongDistanceCall(number: String, date: String, duration: Int, val cityCode: String) : PhoneCall(number, date, duration)

import java.util.Scanner

fun main() {
    val calls = mutableListOf<PhoneCall>()
    val s = Scanner(System.`in`)

    while (true) {
        print("1-Местный 2-Межгород 3-Все 0-Выход: ")
        when (s.nextLine()) {
            "1" -> {
                print("Номер: "); val n = s.nextLine()
                print("Дата: "); val d = s.nextLine()
                print("Мин: "); val dur = s.nextLine().toInt()
                calls.add(LocalCall(n, d, dur))
            }
            "2" -> {
                print("Номер: "); val n = s.nextLine()
                print("Дата: "); val d = s.nextLine()
                print("Мин: "); val dur = s.nextLine().toInt()
                print("Код: "); val code = s.nextLine()
                calls.add(LongDistanceCall(n, d, dur, code))
            }
            "3" -> calls.forEach { println("${it::class.simpleName}: ${it.number} ${it.date} ${it.duration}мин") }
            "0" -> return
        }
    }
}