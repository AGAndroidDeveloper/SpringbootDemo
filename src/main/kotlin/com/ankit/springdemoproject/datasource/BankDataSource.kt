package com.ankit.springdemoproject.datasource

import com.ankit.springdemoproject.model.Bank

interface BankDataSource {

    fun getBanks(): List<Bank>

    fun updateBank(bank: Bank)

    fun deleteBank(bank: Bank)

    fun createBank(bank: Bank): Bank
}