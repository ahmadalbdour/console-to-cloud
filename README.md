# Console to Cloud: code for the book

Code for *Console to Cloud: The Full Stack Java Developer's Path from First Program to Live Website* by Ahmad Al Bdour.

The book uses two repositories:

| Repository | What is in it |
|---|---|
| **console-to-cloud** (this one) | short programs, SQL scripts and web examples, sorted by chapter, plus the final project templates |
| [courseorchard](https://github.com/ahmadalbdour/courseorchard) | the complete CourseOrchard application, with a Git tag for every version from `v0.1` to `v3.0` |

## Get the code

Without Git: choose **Code**, then **Download ZIP**, and unpack the file.

With Git:

```
git clone https://github.com/ahmadalbdour/console-to-cloud.git
```

## Run an example

The Java examples need JDK 21 or newer; the book uses Java 25. Each file in `chapter-03` and `chapter-04` runs on its own:

```
cd console-to-cloud/chapter-03
java LoopPatterns.java
```

The Java files in `chapter-06` also need MySQL and the MySQL driver. Section 6.9 of the book explains both. The SQL scripts use the tables and sample data that CourseOrchard `v0.10` creates when you run it once with `--db`.

## Files by section

### Chapter 3: Data Structures and Algorithms

| Section | Files in `chapter-03` |
|---|---|
| 3.1, 3.2 | `L31_BigO.java`, `LoopPatterns.java` |
| 3.4 | `L32_MyArrayList.java` |
| 3.5 | `LinkedListVariants.java`, `L38_LinkedStackQueue.java` |
| 3.6 | `StackApplications.java`, `L38_LinkedStackQueue.java` |
| 3.7 | `RadixSort.java`, `L38_LinkedStackQueue.java` |
| 3.8 | `L33_Recursion.java` |
| 3.9 | `SelectionSort.java`, `L34_Sorting.java` |
| 3.10 | `L35_BinarySearch.java` |
| 3.11 | `L36_MyHashMap.java`, `LinearProbingMap.java` |
| 3.12 | `L37_Patterns.java` |
| 3.13 | `L39_BST.java`, `BSTDelete.java` |
| 3.14 | `HeapSort.java`, `L310_Heap.java` |
| 3.15 | `L311_Graphs.java`, `TopologicalSort.java` |
| 3.16 | `Trie.java` |
| 3.17 | `L312_DP.java` |

### Other chapters

| Section | Files |
|---|---|
| 4.6 | `chapter-04/RectangleSquare.java` |
| 6.4 to 6.6 | `chapter-06/queries.sql` |
| 6.7 | `chapter-06/transactions.sql` |
| 6.8 | `chapter-06/indexes.sql` |
| 6.9 | `chapter-06/FirstQuery.java`, `chapter-06/InjectionDemo.java` |
| 7.6 | `chapter-07/js-for-java-devs.js` |
| 7.7 | `chapter-07/marks.html` |
| 7.8 | `chapter-07/async-demo.mjs`, `chapter-07/course.xml` |
| Chapter 12 | `chapter-12/templates` (final project) |

The numbers in names such as `L32_MyArrayList.java` are not section numbers. Use the table above.

## Found a mistake?

Look at [ERRATA.md](ERRATA.md) first. If it is not listed, open an issue with the page number.

## License

The code in this repository is under the [MIT License](LICENSE). The license does not cover the text, figures or cover of the book, which remain © 2026 Ahmad Al Bdour, all rights reserved.
