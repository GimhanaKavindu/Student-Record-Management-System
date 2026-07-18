# Student Record Management System

A console-based Java application built for the **ICT 143-2: Data Structures and Algorithms**
practical assignment (Uva Wellassa University of Sri Lanka). It manages student records while
demonstrating the practical use of multiple core data structures and algorithms.

## Project Overview

The system lets an administrator add, search, delete, and list student records, manage a
queue of pending admission requests, and undo accidental deletions. It was designed
specifically to showcase meaningful, justified use of data structures rather than using
them incidentally.

## Data Structures Used

| Data Structure | Where It's Used | Why |
|---|---|---|
| **HashMap** | `StudentDatabase` — primary index by student ID | O(1) average-case lookup, insert, and delete by ID |
| **Binary Search Tree (custom)** | `StudentBST` — secondary index by student ID | Keeps records sorted automatically; O(log n) average search; in-order traversal gives sorted listing "for free" |
| **Stack** | `UndoManager` — deletion history | LIFO order is a natural fit for "undo last action" |
| **Queue** | `AdmissionQueue` — pending admission requests | FIFO order matches real-world "first come, first served" admission processing |

## Algorithms Implemented

- **BST insertion / search / deletion / in-order traversal** — recursive implementations in `StudentBST.java`
- **Merge Sort** (custom, O(n log n)) — sorts students by marks in descending order, in `MergeSort.java`
- **Hash-based search vs. Tree-based search comparison** — the app times both search methods on every ID lookup, useful for discussing time complexity in the report

## Project Structure

```
StudentRecordSystem/
├── src/
│   ├── model/
│   │   └── Student.java              # Student data model
│   ├── datastructures/
│   │   ├── StudentBST.java           # Custom Binary Search Tree
│   │   ├── StudentDatabase.java      # HashMap + BST combined storage
│   │   ├── UndoManager.java          # Stack-based undo
│   │   └── AdmissionQueue.java       # Queue-based admission requests
│   ├── util/
│   │   └── MergeSort.java            # Custom merge sort algorithm
│   └── app/
│       └── Main.java                 # Console menu / entry point
└── README.md
```

## How to Run

### Requirements
- Java JDK 8 or later installed (`javac` and `java` on your PATH)

### Compile
```bash
cd StudentRecordSystem/src
javac -d ../out model/Student.java datastructures/*.java util/*.java app/Main.java
```

### Run
```bash
cd ../out
java app.Main
```

### Using an IDE (IntelliJ / Eclipse / VS Code)
1. Open the `StudentRecordSystem` folder as a project.
2. Mark `src` as the source root.
3. Run `app.Main`.

## Features / Menu

1. Add Student
2. Delete Student
3. Undo Last Deletion
4. Search Student by ID (shows HashMap vs BST search time in nanoseconds)
5. Display All Students sorted by ID (BST in-order traversal)
6. Display All Students sorted by Marks (custom Merge Sort, descending)
7. Add Pending Admission Request (enqueue)
8. Process Next Admission Request (dequeue + admit)
9. Exit

## Sample Usage

```
Enter ID: S001
Enter Name: Kasun Perera
Enter Age: 21
Enter Department: ICT
Enter Marks: 78.5
Student added successfully.
```

## Author

[Your Name Here] — ICT 143-2, Uva Wellassa University of Sri Lanka

## License

This project is submitted as coursework for academic purposes.
