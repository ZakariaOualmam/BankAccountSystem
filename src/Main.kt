package com.example.bankacountsystem

class BankAccount(
    val accountNumber: Number,
    val ownerName: String,
    var balance: Double
)
{
    fun deposit(amount: Double){
        if(amount > 0){
            balance += amount
            println("Deposit successful")
        }else{
            println("Invalid deposit amount")
        }
    }

    fun withdraw(amount: Double){
        if (amount <= balance){
            balance -= amount
            println("Withdrawal successful.")

        }else if(amount > balance){
            println("Insufficient balance")
        }else{
            println("Invalid withdrawal amount")
        }
    }
    fun displayBalance(){
        println("Account Balance: $balance")
    }
}


fun main(){
    val C1 = BankAccount(362, "Omar", 0.0)
    val C2 = BankAccount(542, "Salma", 500.0)
    println("Account Omar")
    C1.displayBalance()
    C1.deposit(30.0)
    C1.displayBalance()
    C1.withdraw(100.0)

    println("Account Salma")
    C2.withdraw(400.0)
    C2.displayBalance()
}