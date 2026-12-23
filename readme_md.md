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
[Paste the console output from running `java WalletTest` here]
```

### Question 2 Output (`VehicleTest`)
```text
[Paste the console output from running `java VehicleTest` here]
```

### Question 3 Output (`PayrollTest`)
```text
[Paste the console output from running `java PayrollTest` here]
```

### Question 4 Output (`NotificationTest`)
```text
[Paste the console output from running `java NotificationTest` here]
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

* **Did I use an AI tool?** [Yes / No]
* **How it was used:** [e.g., I used an AI tool to help structure this README template and clarify OOP concepts/compiler errors, but wrote and tested the Java code myself.]