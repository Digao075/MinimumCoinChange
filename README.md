# 🪙 Coin Change Optimizer (Java 17)

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Algorithms](https://img.shields.io/badge/Algorithm-Dynamic_Programming-blue?style=for-the-badge)
![Clean Code](https://img.shields.io/badge/Design-Clean_Architecture-success?style=for-the-badge)

A high-performance implementation of the "Minimum Coin Change" problem. This project demonstrates proficiency in **Dynamic Programming (DP)**, **Memoization**, and **Defensive Programming** using modern Java 17 standards.



## 🚀 Key Technical Features

* **Dynamic Programming Logic:** Implements a top-down recursive strategy with **Memoization** to reduce time complexity from exponential $O(C^A)$ to linear $O(A \times C)$, where $A$ is the amount and $C$ is the number of coin denominations.
* **Modern Java 17 Standards:** Utilizes local variable type inference (`var`) and immutable collection factories (`List.of`) for cleaner, more readable code.
* **Defensive Design:** Robust input validation ensures the system handles `null` or empty data sets gracefully without runtime crashes.
* **Code Quality:** Strictly adheres to clean code principles, including meaningful naming conventions and the **Separation of Concerns** between public APIs and internal logic.

## 🧠 Algorithmic Breakdown

The solution avoids redundant calculations by caching results in a `Map<Integer, Integer>`.

1.  **Base Cases:** Handles zero (success) and negative amounts (invalid path) immediately.
2.  **Memoization Check:** Checks the cache before initiating a recursive branch.
3.  **Recursive Optimization:** Iterates through available denominations to identify the shortest path to the target amount.
