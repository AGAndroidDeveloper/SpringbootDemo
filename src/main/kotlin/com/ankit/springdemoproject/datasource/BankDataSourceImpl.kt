package com.ankit.springdemoproject.datasource

import com.ankit.springdemoproject.model.Bank
import com.ankit.springdemoproject.model.DummyBankData.generate20Entries
import org.springframework.stereotype.Repository

@Repository
class BankDataSourceImpl : BankDataSource {
    val bankList = generate20Entries()
    override fun getBanks(): List<Bank> {
        return bankList
    }


    override fun updateBank(bank: Bank) {
        val bankFind = bankList.find {
            it.accountNumber == bank.accountNumber
        }

        if (bankFind != null) {
            bankFind.apply {
                this.accountName = bank.accountName
                this.accountNumber = bank.accountNumber
                this.balance = bank.balance
                this.trust = bank.trust
                this.accountOpenDate = bank.accountOpenDate
                this.openingBalance = bank.openingBalance
                this.closingBalance = bank.closingBalance
            }
        } else {
            // throw error that not found
        }

    }

    override fun deleteBank(bank: Bank) {
        bankList.toMutableList().removeIf { it.accountNumber == bank.accountNumber }
    }

    override fun createBank(bank: Bank): Bank {
        if (bankList.find { it.accountNumber == bank.accountNumber } == null) {
            bankList.toMutableList().add(bank)
        }

        return bankList[bankList.indexOfFirst { it.accountNumber == bank.accountNumber }]
    }

}