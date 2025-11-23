package com.ankit.springdemoproject.model

data class Bank(
    var accountNumber: String,
    var accountName: String,
    var balance: Double,
    var trust: Double,
    var openingBalance: Double,
    var closingBalance: Double,
    var accountOpenDate: Long
)


