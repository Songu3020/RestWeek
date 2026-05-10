def deposit(amount, account_balance, transaction):

    account_balance = account_ + amount

    message = f"Deposited: ₦{amount} | New Balance: ₦{account_balance}"
    print(message)

    transaction.append(message)

    return account_balance



def withdraw(amount, account_balance, transaction):

    if amount <= account_balance:

        account_balance = account_balance - amount

        message = f"Withdraw: ₦{amount} | New Balance: ₦{account_balance}"
    else:
        message = "Withdraw failed: insuffient funds"

    print(message)

    transaction.append(massage)

    return account_balance



def show_transaction(transactions):
    
    if len(transactions) == 0:
    
        print("No transaction yet")
    
    else:
        for transaction in transactions:
        
            print(transaction)


    account_balance = 0
    transactions = []

    whlile True:

        print("\n1. Deposit")
        print("2. Withdraw")
        print("3. Show Trascations")
        print("4. Exit")

        user_choice = input("Ente your choice: ")


        if user_choice == "1":
           amount = int(input("Enter amount"))
           account_balance = deposit(amount, account_balance,transactions)


        elif user_choice == "2":
           amount = int(input("Enter amount"))
           account_balance = withdraw(amount, account_balance,transcation)

        elif user_choice == "3":
            show_transactions(transactions)

        elif choice == "4":
            print(f"Final Balance: ₦{account_balance}")
            break
          


    
    





