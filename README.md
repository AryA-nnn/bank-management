# NoBank Of India: Bank Management System

A console-based bank management application written in Java. It lets a user open
savings and current accounts, deposit, withdraw, transfer money between accounts,
and run month-end processing, all from an interactive menu.

I built it to practise object-oriented programming: encapsulation, inheritance,
abstract classes, polymorphism, interfaces, and packages.

## Features

1. Show all accounts
2. Open a savings account (earns 4% interest at month end; must keep a minimum balance of 100)
3. Open a current account (charged a fee of 5 at month end)
4. Deposit into an account by holder name
5. Withdraw from an account by holder name
6. Transfer between two accounts (money only moves if the withdrawal succeeds)
7. Month end (applies interest to savings accounts and fees to current accounts)
8. Exit

Account lookups ignore capital letters, and duplicate holder names are refused.

## Project structure

```
bank-management/
  src/
    bank/
      Summarizable.java    interface: anything that can describe itself
      BankAccount.java     abstract base class (name, balance, deposit, withdraw)
      SavingsAccount.java  interest + minimum balance rule
      CurrentAccount.java  monthly fee
      Bank.java            holds the accounts; all banking operations
    app/
      Main.java            menu and user input (the only class that reads the keyboard)
  README.md
```

## Design notes

- **Separation of concerns:** `Main` handles input and output; `Bank` does the work.
  `Bank` methods take their inputs as parameters, so they can be tested without typing.
- **Encapsulation:** the balance is `private`. The only ways to change it are
  `deposit` and `withdraw`, which enforce the rules. Interest is added through a
  `protected` method that only subclasses in the `bank` package can use.
- **Polymorphism:** `Bank` calls `monthEnd()` on every account without checking its type.
  Each account type decides what month end means for it.
- **Safe transfers:** `withdraw` returns `true` or `false`, so a transfer only deposits
  into the second account if the withdrawal succeeded. The total amount of money never changes.

  - **Custom exceptions:** failed operations are reported with exceptions that carry their
  own message, instead of `true`/`false` results or messages printed deep inside the classes.
  `Bank` and the accounts throw; `Main` catches and talks to the user.
- **Accounts in a `HashMap`:** accounts are stored by holder name in lowercase, so lookups
  are direct and ignore capital letters. A second account with the same name is refused.
- **Input validation:** the menu reads numbers through helper methods that keep asking
  until the user enters a valid number, so typing letters never crashes the program.

## Error handling

| Exception | Thrown when |
|-----------|-------------|
| `InvalidAmountException` | a withdrawal amount is zero or negative |
| `InsufficientFundsException` | a withdrawal is larger than the balance, or would take a savings account below its minimum balance |

- `BankAccount.withdraw` and `SavingsAccount.withdraw` declare `throws` for both exceptions.
- `Bank.transfer` catches them: if the withdrawal fails, the deposit never happens, so no
  money is created or lost.
- `CurrentAccount.monthEnd` catches them, so one account that cannot pay its fee does not
  stop month end for the other accounts.
- `Main` catches them when the user withdraws from the menu and shows the message.
- Non-numeric input is handled separately, by the input helpers in `Main`.

## How to run

Requires JDK 25 (or any recent JDK). From the project root:

```
javac -d out src/bank/*.java src/app/*.java
java -cp out app.Main
```

## Sample session

```
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
5
Enter the name of the account you want to withdraw from:
ram
Enter the amount you want to withdraw:
0
Cannot withdraw 0.0: the amount should be positive.
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
5
Enter the name of the account you want to withdraw from:
ram
Enter the amount you want to withdraw:
2000
Insufficient Balance you have 1000.0 but tried to withdraw 2000.0
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
5
Enter the name of the account you want to withdraw from:
ram
Enter the amount you want to withdraw:
950
Cannot withdraw 950.0 because your balance is 1000.0 and you have to keep a minimum balance of 100.0
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
1
Account Holder: ram Balance: 1000.0
Account Holder: tam Balance: 500.0
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
6
Enter the name of the account you want to withdraw from:
ram
Enter the name of the account you want to transfer to:
tam
Enter the amount you want to tranfer:
900
Amount 900.0 withdrawn successfully from ram
Amount 900.0 deposited successfully to tam's account from ram
Amount 900.0 deposited successfully to tam
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
1
Account Holder: ram Balance: 100.0
Account Holder: tam Balance: 1400.0
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
6
Enter the name of the account you want to withdraw from:
ram
Enter the name of the account you want to transfer to:
tam
Enter the amount you want to tranfer:
1
Cannot withdraw 1.0 because your balance is 100.0 and you have to keep a minimum balance of 100.0
The transfer was cancelled
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
9
Invalid option, please choose from the options provided
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
0
Invalid option, please choose from the options provided
******Welcome To NoBank Of India*******
******How May I Help You********
******1.Show All Accounts********
******2.Open A Savings Account*******
******3.Open A Current Account*******
******4.Deposit*******
******5.Withdraw*******
******6.Transfer*******
******7.Month End*******
******8.Exit*******
Enter Your Choice:
-3
Invalid option, please choose from the options provided
```

## Known limitations

- Money is stored as `double`, which is fine for learning but not for real banking
  (`BigDecimal` or whole cents would be used instead).
- Amounts with more than two decimal places are accepted and only rounded for display.
- Accounts are held in memory only, so they are lost when the program exits.
- Holder names must be a single word, and two people cannot share a name
  (a real bank would use account numbers).
- `deposit` and "account not found" still print their own messages instead of throwing exceptions.

## Possible improvements

- An `AccountNotFoundException` and an exception-based `deposit`, for consistency
- Account numbers as the key instead of names
- Save and load accounts from a file
- Transaction history