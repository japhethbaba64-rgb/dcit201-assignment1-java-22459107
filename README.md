# DCIT 201 Assignment 1

**Name:** Ayitey Japhet  
**Student ID:** 22459107  
**Repository:** https://github.com/japhethbaba64-rgb/dcit201-assignment1-java-22459107

## Question 1

Run from the `q1-encapsulation` folder:

```
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Withdraw more than balance: false
Withdraw over daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 12a: false
Change PIN to 4321: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 1000.00
Ama's transactions: 3
```

### In your README

There is no `setBalance()` so the balance can only change through `deposit`, `withdraw` and `transfer`, which check the rules. There is no `getPin()` so other code cannot read the PIN and use it. If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN, the daily limit and the transaction count.

## Question 2

Run from the `q2-inheritance` folder:

```
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1000-24 | Capacity: 5
Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60
Reg: GT-9999-23 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 38.00
Reg: AS-4321-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-8765-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### In your README

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error when `Taxi` overrides `getRegistrationNumber()`:

```
Taxi.java:4: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
```

The method is declared `final` in `Vehicle`, so no subclass may replace it.

## Question 3

Run from the `q3-polymorphism` folder:

```
javac *.java
java PayrollTest
```

Output:

```
S001 | Abena Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Esi Quaye | Commission | GHS 2500.00
I004 | Kojo Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Abena Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Esi Quaye sold GHS 20000.00
Kojo Addo is on a fixed amount
```

### In your README

Compile-time polymorphism is the overloaded `calculateBonus` in `Payroll`: the compiler chooses the version from the arguments. Run-time polymorphism is the overriding of `calculatePay()` and `getRole()`: Java chooses the method while the program runs. The array type `Employee[]` only limits which methods can be called. Each element is still an object of its own class, so `toString()` calls that class's `getRole()`.

## Question 4

Run from the `q4-abstraction` folder:

```
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Class is cancelled today. (GHS 0.05)
SMS to 0209876543: Reminder: exam. Reminder: exam... (GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to student@ug.edu.gh: Your results are now available... (GHS 0.00)
FAILED: invalid Email recipient student.ug
Push to tok_abc123456: Library closes at 8pm. (GHS 0.00)
FAILED: invalid Push recipient abc
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to student@ug.edu.gh scheduled for 2027-01-15 09:00
```

### In your README

Compiler error for `new Notification(...)`:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification x = new Notification("a", "b");
                         ^
```

`Notification` is abstract because it has methods with no body, so a plain notification cannot exist. It is a class because all channels share fields, a constructor and `send()`. `Schedulable` is an interface because it is only an ability that some channels have (SMS and email) and others do not (push).

## AI statement

I used Claude (an AI tool by Anthropic). It wrote the Java code, the test programs and the draft of this README, including the written answers.
