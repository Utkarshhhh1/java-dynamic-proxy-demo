# Java Dynamic Proxy Demo 🛡️

A simple, raw Java implementation of the **Dynamic Proxy Design Pattern**.

This project demonstrates how to use `java.lang.reflect.Proxy` and `InvocationHandler` to intercept method calls at runtime. This is the core concept behind how frameworks like **Spring** handle AOP (Aspect-Oriented Programming), Transactions, and Security "under the hood."

## 🚀 How It Works

Instead of calling methods directly on an object, we wrap the object in a **Proxy**.
1. **The Client** (Main class) calls a method on the Proxy.
2. **The Proxy** intercepts the call.
3. **The Invocation Handler** executes custom logic (e.g., logging "hii").
4. **The Real Object** (Man) finally executes the actual method.

### The Flow
`Main` -> `Proxy` -> `InvocationHandler` -> `Real Object (Man)`

## 🛠️ Tech Stack
* **Language:** Java 21
* **Build Tool:** Gradle
* **Libraries:** Lombok (for boilerplate code)
* **Key Concepts:** Java Reflection, Interfaces, Proxy Pattern

## 📂 Project Structure

```text
src/main/java/springbootproxies
├── classes
│   ├── Man.java                     # The Real Object (Implementation)
│   ├── Person.java                  # The Interface (Required for Proxies)
│   └── PersonInvocationHandler.java # The Interceptor (Middleman)
└── Main.java                        # Entry point
