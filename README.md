# Task 4 – Mess Bill Splitter

## Description
A Java-based Mess Bill Splitter that tracks shared expenses among hostel or mess members and calculates who owes whom. It allows users to record expenses, calculate equal contributions, and generate simplified payment settlements.

## What I Did
- Created an `Expense` class to store payer, amount, and purpose.
- Used `ArrayList` to maintain member names and expense records.
- Used `LinkedHashMap` to track the total amount paid by each member.
- Implemented input validation to handle unknown members and invalid expense amounts.
- Calculated total expenses and equal contribution per person.
- Used net balance calculations to identify debtors and creditors.
- Implemented a settlement algorithm to calculate who needs to pay whom.
- Used `printf()` for formatted currency output.

## Difficulties Faced
- Managing multiple members and expense records using Java Collections.
- Calculating individual balances based on total expenses and equal contributions.
- Identifying debtors and creditors accurately.
- Implementing the settlement logic to minimize unnecessary transactions.
- Handling floating-point precision while comparing balances.

## What I Learned
- Practical implementation of Java Collections Framework.
- Working with `ArrayList`, `List`, and `LinkedHashMap`.
- Iterating through and updating collection elements.
- Using Java Streams to calculate total expenses.
- Understanding basic financial calculations and settlement algorithms.
- Implementing input validation and structured program logic.

## Technologies Used
- Java
- Java Collections Framework
- ArrayList
- LinkedHashMap
- Java Streams
