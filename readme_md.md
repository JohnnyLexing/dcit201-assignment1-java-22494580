# DCIT 201: Programming I — Assignment 1
**Object-Oriented Programming Principles in Java**

* **Name:** Jon Fofie JNR
* **Student ID:** 22494580
* **Repository Link:** (https://github.com/JohnnyLexing/dcit201-assignment1-java-22494580)

---

## How to Run Each Question

No `package` statements are used. Each folder compiles and runs independently from the terminal.

### Question 1: Encapsulation (`MoMoWallet`)
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance (`Vehicle` Hierarchy)
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism (`Employee` & `Payroll`)
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction (`NotificationService`)
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Program Outputs

### Question 1 Output (`WalletTest`)
```text
Initial balance: GHS 500.0
Deposit successful: true
Balance after deposit: GHS 700.0
Wrong-PIN withdrawal successful: false
Withdrawal successful: true
Transfer successful: true
Sender balance: GHS 450.0
Recipient balance: GHS 150.0
Transaction count: 3
Daily total: GHS 250.0
PIN change successful: true
```

### Question 2 Output (`VehicleTest`)
```text
Trotro GT-1001-24
Registration: GT-1001-24
Fare for 20.0 km: GHS 50.00
Taxi TX-2002-24
Registration: TX-2002-24
Fare for 20.0 km: GHS 100.00
IntercityBus IC-3003-24
Registration: IC-3003-24
Fare for 20.0 km: GHS 70.00
VipBus VIP-4004-24
Registration: VIP-4004-24
Fare for 20.0 km: GHS 120.00
```

### Question 3 Output (`PayrollTest`)
```text
Employee [EMP001] Ama Mensah - Pay: GHS 2500.00
Hourly Employee [EMP002] Kwame Asare - Pay: GHS 950.00
Commission Employee [EMP003] Akua Boateng - Pay: GHS 4000.00
Intern [EMP004] Yaw Owusu - Pay: GHS 800.00
Ama Mensah default bonus: GHS 250.00
Kwame Asare default bonus: GHS 95.00
Akua Boateng default bonus: GHS 400.00
Yaw Owusu default bonus: GHS 80.00
Custom 15% bonus for Ama: GHS 375.00
Total payroll: GHS 8250.00
```

### Question 4 Output (`NotificationTest`)
```text
Sending SMS notification to +233501234567: Your transfer was successful.
Sending Email notification to student@example.com: Welcome to DCIT 201.
Sending Push notification to device-123: You have a new message.
Scheduled SMS for 2026-12-24 09:00 to +233501234567
Scheduled Email for 2026-12-24 10:30 to student@example.com
Total cost: GHS 0.08
Sent notifications: 3
```

---

## Written Answers ("In your README")

### Question 1: Encapsulation
* **Why there is no `setBalance()` and no `getPin()`:**
  Omitting `setBalance()` ensures the wallet balance can only change through validated operations (`deposit`, `withdraw`, `transfer`). Omitting `getPin()` protects sensitive credentials from being exposed or leaked outside the class; PIN checks happen strictly inside the class methods.
* **What could go wrong if `balance` were `public`:**
  Any external code could directly set `balance` to a negative number, add arbitrary funds without a deposit, or subtract money without checking the PIN, available balance, or `DAILY_LIMIT`. This would also bypass `transactionCount` tracking.

### Question 2: Inheritance
* **Class Hierarchy:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
* **Overriding `getRegistrationNumber()` in `Taxi`:**
  *Compiler error:*
```text
[Paste the exact compiler error here after testing `javac *.java` with the override]
```
  *Explanation:* `getRegistrationNumber()` is declared `final` in `Vehicle`. Marking a method `final` prevents subclasses from overriding it, guaranteeing that a vehicle's registration number cannot be altered or misrepresented by subclasses.

### Question 3: Polymorphism
* **Compile-time vs. Run-time Polymorphism:**
  * *Compile-time polymorphism (method overloading):* The two `calculateBonus` methods in `Payroll` (`calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`). The compiler selects which version to call based on the argument list.
  * *Run-time polymorphism (method overriding / dynamic dispatch):* Looping over `Employee[]` and calling `toString()`, `getRole()`, `calculatePay()`, and `Payroll.totalPayroll()`. The JVM decides which subclass method to invoke at runtime based on the actual object type stored in the array.
* **Why each employee prints the correct role in an `Employee[]` array:**
  Although the reference type is `Employee`, each element refers to a concrete subclass object (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`). Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields directly, Java uses dynamic dispatch to run the overridden versions belonging to each object's actual class.

### Question 4: Abstraction
* **Attempting `new Notification(...)` in `main`:**
  *Compiler error:*
```text
[Paste the exact compiler error here after testing `new Notification(...)` in `NotificationTest`]
```
  *Explanation:* `Notification` is an `abstract` class and contains abstract methods without implementations (`getChannel()`, `isValidRecipient()`, `getCost()`). Java does not allow abstract classes to be instantiated directly; you must instantiate a concrete subclass that implements those methods.
* **Why `Notification` is an abstract class while `Schedulable` is an interface:**
  * `Notification` is an abstract class because all notifications share common state (`recipient`, `message`), a constructor, getters, and a shared concrete workflow (`public final String send()`).
  * `Schedulable` is an interface because scheduling is an optional capability rather than a core "is-a" identity. `SmsNotification` and `EmailNotification` can be scheduled, while `PushNotification` cannot.

---

## AI Tool Usage Statement

* **Did I use an AI tool?** Yes
* **How it was used:** I used an AI tool to help me with the folder structure and to draft the README. It also helped explain some code concepts, but did not write the code for me.