package com.example.Spining

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpiningApplication

enum class CardType {
    MASTERCARD, VISA, MIR
}

fun main() {
    val name: String = "Visa"
    val summatranslation: Int = 78800 //cумма перевода за день
    val alltranslation: Int = 10000 //общая сумма период за месяц

    val namecad = cadname(namecad = name)
    cadsumma(name = namecad, summatr = summatranslation, alltr = alltranslation)
}

fun cadname(namecad: String): String {
    when (namecad) {
        "Mastercad" -> println("Mastercad")
        "Visa" -> println("Visa")
        "Mir" -> println("Mir")
        else -> println("карта не найдена")
    }
    return namecad
}

fun cadsumma(name: String, summatr: Int, alltr: Int): Double {
    return (if (summatr < 150000 && alltr < 600000) {
        if (name == "Mastercard") {
            if (summatr > 750000) {
                val comission = (summatr - 75000) * 0.6 + 20
                val summatr = summatr - comission
                println("Сумма перевода с учетом коммисии: ${summatr} руб.")
            } else {
                println("Сумма перевода с учетом коммисии: ${summatr}руб.")
            }
        } else if (name == "Visa") {
            if (summatr > 75000) {
                val comission = (summatr - 75000) * 0.75 + 35
                val summatr = summatr - comission
                println("Сумма перевода с учетом коммисии: ${summatr}руб.")
            } else {
                println("Сумма перевода с учетом коммисии: ${summatr}руб.")
            }
        } else if (name == "Mir") {
            println("Сумма перевода с учетом коммисии: ${summatr}руб.")

        } else {
            println("error")
        }
    } else {
        "error"
    }) as Double
}

