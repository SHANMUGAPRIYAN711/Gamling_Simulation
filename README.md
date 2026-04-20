# Gambling Simulation Problem

## Overview

This project simulates a **Gambler's betting strategy** over a period of time using Java.
The gambler starts with a fixed stake and places bets until reaching a predefined **profit or loss threshold**.

The implementation follows:

* Structured **Use Case (UC) driven development**
* Clean coding principles
* Proper Git workflow

---

## Problem Statement

A gambler:

* Starts with a **stake of $100**
* Bets **$1 per game**
* Wins or loses based on a random outcome
* Stops playing for the day when:

    * Stake reaches **$150 (50% profit)** OR
    * Stake reaches **$50 (50% loss)**

This process is repeated over multiple days to analyze performance.

---

##  Features / Use Cases

### UC1: Initialize Stake

* Start each day with $100

### UC2: Betting Logic

* Each bet results in:

    * Win (+$1)
    * Loss (-$1)

### UC3: Daily Stop Condition

* Stop when:

    * Profit = +50% OR
    * Loss = -50%

### UC4: Monthly Simulation

* Simulate gambling for **20 days**
* Track total profit/loss

### UC5: Win/Loss Tracking

* Count:

    * Number of winning days
    * Number of losing days

### UC6: Lucky & Unlucky Day

* Identify:

    * Day with maximum profit
    * Day with maximum loss

### UC7: Continue or Stop

* If total profit > 0 → Continue next month
* Else → Stop gambling
---

## Program Flow

```
main()
   ↓
simulateMonth()
   ↓
playGame() → (called for each day)
   ↓
placeBet() → (random win/loss loop)
```

---

## Sample Output

```
Total Money after 20 days: 12
Winning Days: 11
Losing Days: 9
Luckiest Day: Day 5 Profit: 50
Unluckiest Day: Day 12 Loss: -50
Continue Gambling Next Month
```

---
### Sample Commands

```
git checkout -b feature/UC1
git add .
git commit -m "Add: UC1 - Initial stake setup"
git checkout main
git merge feature/UC1
git push origin main
```

---
