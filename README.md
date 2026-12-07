<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg">
    <source media="(prefers-color-scheme: light)" srcset=".github/assets/banner-light.svg">
    <img src=".github/assets/banner-dark.svg" width="100%" alt="E-commerce Console App: four architecture layers stack up.">
  </picture>
</p>

A Java console application that lays out the layers of an e-commerce system before any business logic is written: `ui`, `controller`, `service` and `repository`. Only the customer sign-up path is wired up so far.

![Java](https://img.shields.io/badge/Java-2B2D42?logo=openjdk&logoColor=EF233C)
![Architecture](https://img.shields.io/badge/architecture-layered-2B2D42?labelColor=2B2D42&color=8D99AE)
![Status](https://img.shields.io/badge/status-skeleton-EF233C?labelColor=2B2D42)

## What works

`Main` shows a menu with one option, **1. SignUp**. Choosing it asks for an ID, first name, last name, email, phone number and password, builds a `Customer`, and hands it to `CustomerController`, which prints `handling signup for: <first name> <last name>`. Nothing is stored yet.

```mermaid
flowchart TD
    M["Main<br/>menu: 1. SignUp"] --> UI["ui.CustomerMenu<br/>reads the sign-up fields"]
    UI --> C["controller.CustomerController<br/>prints the sign-up"]
    C -.-> S["service.*<br/>empty classes"]
    S -.-> R["repository.*<br/>empty classes"]
```

The `controller`, `service` and `repository` packages also contain empty classes for orders, payments and products. One file in `repository`, `ProductController.java`, looks misplaced (it is a controller by name).

## Run it

You need JDK 21 or newer.

```bash
git clone https://github.com/Nayeemshaik29/ecommerce-app.git
cd ecommerce-app
javac -d out $(find src -name '*.java')
java -cp out Main
```

The program waits for input at the menu, so run it in a terminal and not with piped input.

## Next steps

Store customers in the repository layer, fill in the service classes, and add menus for products, orders and payments.

## Project structure

```
src/
├── Main.java
└── com/stschool/ecommerce/
    ├── ui/          CustomerMenu
    ├── controller/  Customer, Order, Payment, Product
    ├── service/     Customer, Order, Payment, Product (empty)
    ├── repository/  Customer, Order, Payment (empty)
    └── model/       Customer
```

## Author

**Shaik Nayeem Basha**, Associate Software Engineer.
[GitHub](https://github.com/Nayeemshaik29) · [LinkedIn](https://www.linkedin.com/in/nayeem-shaik29/)
