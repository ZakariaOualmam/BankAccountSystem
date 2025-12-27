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
    val listAccounts = mutableListOf<BankAccount>()
    while (true){
        println("\n===== BANK MENU =====")
        println("1. Create Account")
        println("2. Deposit")
        println("3. Withdraw")
        println("4. Show Account")
        println("5. Exit")
        print("Choose an option: ")
        when (readLine()?.toIntOrNull()) {
            1 -> {
                println("Enter account number: ")
                val accountNumber = readLine()!!.toInt()

                println("Enter owner Name: ")
                val ownerName = readLine()!!

                println("Enter initial balance: ")
                val balance = readLine()!!.toDouble()

                listAccounts.add(BankAccount(accountNumber , ownerName, balance))
                println("Account created successfully")
            }
            2-> {
                println("Enter account number: ")
                val number = readLine()?.toIntOrNull()
                val accountNumber = listAccounts.find {it.accountNumber == number}
                if (accountNumber != null){
                    println ("Enter deposit amount: ")
                    val amount = readLine()!!.toDouble()
                    accountNumber.deposit(amount)
                }else{
                    println("Account not found")
                }
            }

            3-> {
                println("Enter account number")
                val number = readLine()?.toIntOrNull()
                val accountNumber = listAccounts.find {it.accountNumber == number}
                if (accountNumber != null){
                    println ("Enter amount to withdraw: ")
                    val amount = readLine()!!.toDouble()
                    accountNumber.withdraw(amount)
                }else{
                    println("Account not found")
                }
            }
            4->{
                println("Enter account number")
                val number = readLine()?.toIntOrNull()
                val accountNumber = listAccounts.find {it.accountNumber == number}
                if (accountNumber != null){
                    accountNumber.displayBalance()
                }else{
                    println("Account not found")
                }
            }
            5->{
                println("Goodbye!")
                break
            }
            else -> println("Invalid choice")
        }
    }
}