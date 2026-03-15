# N2 Exercise 2 - Generic Varargs

## 📌 Exercise Description
Adapt the generic method to accept a variable number of generic arguments (varargs). Addresses unchecked warnings using @SafeVarargs.

## ✨ Functionalities
- printAll() accepts any number of generic arguments
- @SafeVarargs annotation suppresses unchecked warnings safely
- Reuses Person class from N1 Exercise 2
- Works with any type and any number of arguments

## ⚠️ Varargs and Generics Warning
Using generic varargs (T... elements) generates an unchecked warning at compile time because Java cannot guarantee type safety when mixing generics and varargs arrays. @SafeVarargs tells the compiler the method handles the varargs array safely and does not cause heap pollution.

## 🛠 Technologies
- Java 21
- Java Generics (@SafeVarargs, varargs)
- Maven
