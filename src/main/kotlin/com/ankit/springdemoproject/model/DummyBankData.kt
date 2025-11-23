package com.ankit.springdemoproject.model


import kotlin.random.Random
import kotlin.time.Clock

import java.time.Instant
import java.time.temporal.ChronoUnit

/**
 * Utility object to generate 20 dummy Bank account entries.
 */
object DummyBankData {

    private val names = listOf(
        "Alice Johnson", "Bob Smith", "Charlie Brown", "Diana Prince", "Ethan Hunt",
        "Fiona Glenanne", "George Lopez", "Hannah Montana", "Ivy Lynn", "Jack Bauer",
        "Kelly Severide", "Liam Neeson", "Mia Toretto", "Noah Reed", "Olivia Pope",
        "Peter Parker", "Quinn Fabray", "Rachel Green", "Steve Rogers", "Tina Fey"
    )

    private val baseTimestamp = Instant.now().minus(365 * 3, ChronoUnit.DAYS).toEpochMilli()

    fun generate20Entries(): List<Bank> {
        val bankAccounts = mutableListOf<Bank>()
        val random = Random(42) // Use a fixed seed for repeatable data

        for (i in 1..20) {
            val name = names[i - 1]
            val number = "AC${(1000000000L + i * 10000 + random.nextInt(9999))}"

            // Generate realistic-ish balances
            val baseBalance = (random.nextDouble(10000.0, 500000.0) * 100).toLong() / 100.0
            val opening = (baseBalance * random.nextDouble(0.8, 1.2) * 100).toLong() / 100.0
            val closing = (baseBalance * random.nextDouble(0.9, 1.1) * 100).toLong() / 100.0
            val currentBalance = (opening + (closing - opening) * random.nextDouble(0.1, 0.9) * 100).toLong() / 100.0

            // Trust score between 0.0 and 1.0, leaning towards higher for positive balances
            val trustScore = (random.nextDouble(0.5, 0.99) * 100).toLong() / 100.0

            // Account open date spread across the last 3 years
            val openDate = baseTimestamp + random.nextLong(0, 365 * 3 * 24 * 60 * 60 * 1000L)

            bankAccounts.add(
                Bank(
                    accountNumber = number,
                    accountName = name,
                    balance = currentBalance,
                    trust = trustScore,
                    openingBalance = opening,
                    closingBalance = closing,
                    accountOpenDate = openDate
                )
            )
        }
        return bankAccounts
    }
}