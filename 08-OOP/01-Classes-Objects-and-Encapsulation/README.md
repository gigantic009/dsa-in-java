# Classes, Objects and Encapsulation

## Theory

A class defines a type. An object is one instance of that type, with its own instance fields. Constructors establish the initial state; methods define the operations that can change or read that state.

- `this` refers to the current object and distinguishes a field from a parameter with the same name.
- `static` members belong to the class rather than to one object.
- `private` fields prevent callers from changing state directly.
- Getters expose selected information; setters are not required when they would allow an invalid state.

## Student example

`Student` has two `final` fields. Its constructor rejects a blank name and a non-positive roll number. Once constructed, the object's name and roll number cannot be reassigned.

## BankAccount example

`BankAccount` keeps its balance private and protects the invariant that the balance is finite and non-negative.

```java
BankAccount account = new BankAccount(100.0);

account.deposit(25.0);   // true
account.withdraw(40.0); // true
account.withdraw(200.0); // false

System.out.println(account.getBalance()); // 85.0
```

- The constructor rejects a negative or non-finite initial balance.
- `deposit` rejects non-finite, non-positive or overflowing amounts.
- `withdraw` rejects non-finite, non-positive or unaffordable amounts.
- A rejected operation returns `false` and leaves the balance unchanged.
- Each operation takes O(1) time and O(1) auxiliary space.

This example uses `double` for a simple OOP demonstration. Do not use binary floating-point values for real currency calculations; use `BigDecimal` or integer minor units with an explicit rounding policy.

## Practice checkpoint

1. Create two Student objects with different values and show that their instance fields are independent.
2. Try a blank name and a zero roll number. Explain why the constructor rejects them.
3. Try a negative deposit, NaN, positive infinity and a withdrawal larger than the balance.
4. After each rejected operation, check that the balance is unchanged.
5. Explain why the balance field is private and why the class does not provide a general-purpose setter.
