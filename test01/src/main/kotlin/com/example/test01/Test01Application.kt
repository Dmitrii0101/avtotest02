package com.example.test01

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class Test01Application

import java.util.*

//	click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
enum class CardType {
    MASTERCARD, VISA, MIR
}

fun calculateCommission(
    cardType: CardType = CardType.MIR,
    previousTransfers: Double = 0.0,
    transferAmount: Double
): Double {
    if (transferAmount > 150_000) {
        throw IllegalArgumentException("Превышен дневной лимит переводов")
    }
    if (previousTransfers + transferAmount > 600_000) {
        throw IllegalArgumentException("Превышен месячный лимит переводов")
    }

    return when (cardType) {
        CardType.MASTERCARD -> {
            if (previousTransfers + transferAmount <= 75_000) {
                0.0
            } else {
                val excessAmount = (previousTransfers + transferAmount - 75_000).coerceAtLeast(0.0)
                (excessAmount * 0.006 + 20).coerceAtLeast(0.0)
            }
        }

        CardType.VISA -> {
            (transferAmount * 0.0075).coerceAtLeast(35.0)
        }

        CardType.MIR -> 0.0
    }
}

fun main() {
    println(calculateCommission(CardType.MASTERCARD, 0.0, 150_00.0))
    println(calculateCommission(CardType.VISA, 0.0, 1000.0))
    println(calculateCommission(CardType.MIR, 0.0, 100_000.0))
}
