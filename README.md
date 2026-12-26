# 🚀 Sorting ArrayList Using Lambda Expression in Java

## 📌 Project Overview

This project demonstrates how to sort an `ArrayList` of integers in **descending order** using a Lambda Expression and the `Comparator` functional interface in Java.

Instead of implementing a separate Comparator class, this program uses a concise lambda expression to define custom sorting logic.

## ✨ Features

- Uses Java Lambda Expressions.
- Implements the `Comparator` functional interface.
- Sorts an ArrayList in descending order.
- Uses `Collections.sort()` for sorting.
- Demonstrates functional programming concepts in Java.

## 🛠️ Technologies Used

- Java
- Lambda Expressions
- Functional Interfaces
- Comparator Interface
- ArrayList
- Collections Framework

## 📂 Project Structure

```text
SortArrayList/
│
└── functionalInterface/
    └── SortArrayList.java
```

## 💻 Source Code

```java
package functionalInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SortArrayList {
    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(50);
        al.add(20);
        al.add(60);
        al.add(80);
        al.add(10);
        al.add(5);
        al.add(500);
        al.add(30);
        al.add(40);
        al.add(90);

        Comparator<Integer> c =
            (i1, i2) -> (i1 < i2) ? 1 :
                        (i1 > i2) ? -1 : 0;

        Collections.sort(al, c);

        System.out.println(al);
    }
}
```

## ▶️ How to Run

**Step 1:** Install Java JDK.

**Step 2:** Compile the program from the source directory:

```bash
javac -d . SortArrayList.java
```

**Step 3:** Run the program:

```bash
java functionalInterface.SortArrayList
```

## 📤 Output

```text
[500, 90, 80, 60, 50, 40, 30, 20, 10, 5]
```

## 🔍 Understanding the Lambda Expression

```java
Comparator<Integer> c =
    (i1, i2) -> (i1 < i2) ? 1 :
                (i1 > i2) ? -1 : 0;
```

**Explanation:**

- `Comparator<Integer>`: Functional interface used to define custom sorting logic.
- `(i1, i2)`: Two elements being compared.
- `->`: Lambda operator.
- `i1 < i2`: Returns `1` to place the smaller element after the larger element.
- `i1 > i2`: Returns `-1` to place the larger element before the smaller element.
- `0`: Indicates both elements are equal.

This logic sorts the elements in descending order.

## 📚 What I Learned

- Understanding Lambda Expressions in Java.
- Working with Functional Interfaces.
- Using the Comparator interface.
- Implementing custom sorting logic.
- Sorting collections in descending order.
- Understanding how lambda expressions make code more concise.

## 🔮 Future Improvements

- Implement ascending order sorting.
- Accept ArrayList elements dynamically from the user.
- Explore `Comparator.reverseOrder()`.
- Use `ArrayList.sort()` with lambda expressions.

## 👨‍💻 Author

Created as part of my Java programming learning journey to strengthen my understanding of Lambda Expressions and Functional Programming.

⭐ If you find this project useful, don't forget to star the repository!
