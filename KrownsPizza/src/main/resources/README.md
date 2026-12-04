
<div align="center">

# P I Z Z A - L I C I O U S

### GOOD TASTE. BAD INFLUENCE.

![Java](https://img.shields.io/badge/Java-17-FF2363?style=for-the-badge&logo=openjdk)
![IntelliJ](https://img.shields.io/badge/IntelliJ-IDEA-101010?style=for-the-badge&logo=intellijidea)
![Status](https://img.shields.io/badge/STATUS-ONLINE-9EFF00?style=for-the-badge)

```text
> INITIALIZING SYSTEM...
> ORDER TERMINAL ONLINE
> RECEIPT MANAGER CONNECTED
> ACCESS GRANTED
```

</div>

---

## // PROJECT OVERVIEW

PIZZA-LICIOUS is a Java-based pizza ordering application
that allows customers to customize pizzas, purchase drinks
and garlic knots, calculate order totals, and generate
individual receipts.

The application features a custom terminal interface
inspired by the DedSec aesthetic from Watch Dogs 2,
including animated text, glitch effects, loading bars,
and ANSI colors.

## // SYSTEM FEATURES

- Fully customizable pizzas
- Personal, medium, and large pizza sizes
- Four different crust types
- Regular and premium toppings
- Extra toppings and stuffed crust
- Drinks and garlic knots
- Automatic price calculations
- Duplicate topping prevention
- Individual timestamped receipts
- Centralized CSV order history
- Animated startup and checkout sequences
- Custom ASCII artwork and colored menus

## // PROJECT STRUCTURE

```text
PIZZA-licious/
├── receipts/
├── src/
│   └── main/
│       ├── java/
│       │   └── org.example/
│       │       ├── Main.java
│       │       ├── UserInterface.java
│       │       ├── MenuItem.java
│       │       ├── Pizza.java
│       │       ├── Topping.java
│       │       ├── Drink.java
│       │       ├── GarlicKnots.java
│       │       ├── Order.java
│       │       ├── ReceiptManager.java
│       │       └── Animations.java
│       └── resources/
│           └── orders.csv
└── README.md
```

## // CLASS BREAKDOWN

| Class | Responsibility |
|---|---|
| Main | Starts the application |
| UserInterface | Handles customer input and navigation |
| MenuItem | Defines shared product methods |
| Pizza | Manages pizza customization and pricing |
| Topping | Manages topping categories and extra charges |
| Drink | Calculates beverage prices |
| GarlicKnots | Represents garlic knot purchases |
| Order | Stores purchased items and calculates totals |
| ReceiptManager | Saves receipts and CSV order history |
| Animations | Controls visual effects and terminal styling |

## // PROGRAMMING CONCEPTS

This project demonstrates the following Java concepts:

- Object-oriented programming
- Encapsulation
- Interfaces
- Polymorphism
- ArrayLists
- Exception handling
- File reading and writing
- StringBuilder
- BigDecimal
- LocalDateTime
- DateTimeFormatter
- ANSI escape codes

## // RECEIPT SYSTEM

Every successfully completed order generates an individual
text receipt inside the receipts directory.

Receipt naming format:

```text
yyyyMMdd-HHmmss.txt
```

Example:

```text
20261203-211530.txt
```

Completed orders are also recorded inside:

```text
src/main/resources/orders.csv
```

## // HOW TO RUN

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure Java JDK 17.
4. Open Main.java.
5. Run the main method.
6. Begin customizing your order.

## // FUTURE DEVELOPMENT

- Graphical user interface
- Interactive 3D pizza customization
- Database integration
- Customer accounts
- Restaurant management dashboard
- Custom sound effects
- Online ordering system

---

<div align="center">

### CONNECTION TERMINATED.

**Hope you got a good taste of our bad influence.**

Thanks for choosing us.

</div>
