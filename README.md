# Order Management System

A Java desktop application built with a **Layered Architecture** to manage clients, products, and synchronized order processing.

<p align="center">
  <img src="interface.png" alt="interface" width="1000">
</p>


## 🏗 System Architecture
The project is divided into four main layers to ensure separation of concerns:
* **Presentation:** Interactive UI developed with **Java Swing**.
* **Business Logic (BLL):** Handles core application rules and data validation.
* **Data Access (DAO):** Manages **MySQL** database communication via JDBC.
* **Model:** Defines the data structures for Clients, Products, and Orders.

## ✨ Key Features
* **Reflection API:** Uses a `ReflectionUtility` to dynamically inspect class fields for automated UI table generation and data mapping.
* **Inventory Management:** Automatically updates product stock levels when orders are placed and validates availability to prevent over-ordering.
* **Data Validation:** Includes specialized validators for email formats, age requirements, and product uniqueness.

## 🛠 Tech Stack
* **Language:** Java.
* **Database:** MySQL.
* **GUI Framework:** Java Swing.
* **Tools:** JDBC, Maven, and Reflection API.

## 🚀 Quick Start
1. **Database:** Run `Dump.sql` to initialize the MySQL schema and sample data.
2. **Configuration:** Set your database credentials in the `ConnectionFactory` class.
3. **Run:** Launch the application via the `main` method in `Start.java`.
