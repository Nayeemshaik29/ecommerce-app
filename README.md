# E-commerce Console App 🛒

<p align="center"><img src="docs/banner.svg" width="100%" alt="E-commerce Console App banner"/></p>

> A **layered Java console application** for customers, products, orders and payments, built to practise clean architecture before moving to Spring.

![Java](https://img.shields.io/badge/Java-orange?logo=openjdk)
![Architecture](https://img.shields.io/badge/architecture-layered-blue)

```mermaid
flowchart TD
    UI["ui<br/>CustomerMenu"] --> C["controller<br/>Customer · Product · Order · Payment"]
    C --> S["service<br/>business rules"]
    S --> R["repository<br/>data access"]
    R --> M["model<br/>Customer ..."]
```

## 🚀 Run

```bash
javac -d out $(find src -name '*.java') && java -cp out Main
```

Grown-up version of this idea: [SentinelBank](https://github.com/Nayeemshaik29/SentinelBank) and [QuickBite](https://github.com/Nayeemshaik29/QuickBite).

---

<p align="center">Built by <a href="https://github.com/Nayeemshaik29"><b>Shaik Nayeem Basha</b></a> · <a href="https://nayeem-shaik.vercel.app">Portfolio</a></p>
