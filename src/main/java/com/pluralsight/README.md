# Pizza-Licioussssss POS System

A Java console Point of Sale (POS) application (`com.pluralsight`) for building custom pizza orders, adding drinks and garlic knots, viewing subtotals, and saving timestamped `.txt` receipts.

## Features

- **Custom Pizzas:** Choose size (`SMALL` $8.50, `MEDIUM` $12.00, `LARGE` $16.50), crust (with optional stuffed crust +$2.50), sauce, cheese, meats, and regular toppings.
- **Drinks & Sides:** Add sized drinks and garlic knots ($1.50) to an active order.
- **Order & Receipt Tracking:** Review live item prices and subtotals, then save completed orders as timestamped `.txt` files in `src/main/resources/receipts/`.

---

## Key Classes

- `UserInterface` — Entry point(In Progress)
- `Order` — Stores `MenuItem` items and calculates order totals.
- `ReceiptTracker` — Saves timestamped receipt files.
- `MenuItem` — Abstract base class extended by `Pizza`, `Drink`, and `GarlicKnots`.
- Enums — `Size`, `Crust`, `Sauce`, `Cheese`, `Meat`, `RegularTopping`.

---

## How to Run

1. Open the project in **IntelliJ IDEA** (Java 17+).
2. Confirm `src/main/resources/receipts/` exists.
3. Run `UserInterface.main(String[] args)` //Not completed for user Experience.

---

## Console Menu

- **`A`** — Create Pizza
- **`B`** — Choose Drink
- **`C`** — Add Garlic Knots
- **`D`** — View Order
- **`E`** — Save Receipt & Checkout
- **`X`** — Exit