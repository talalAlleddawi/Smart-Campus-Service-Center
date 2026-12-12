# 🏫 Campus Service Center

A console-based Java application that simulates a university service desk. Student requests are managed with **custom-built data structures** (no `java.util` collections): a **Queue**, a **Priority Queue**, a **Deque**, and a **Stack** that powers an **Undo** feature.

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)
![Type](https://img.shields.io/badge/Type-Console%20App-blue)
![Data Structures](https://img.shields.io/badge/Data%20Structures-Queue%20%7C%20Priority%20Queue%20%7C%20Deque%20%7C%20Stack-green)
![License](https://img.shields.io/github/license/talalAlleddawi/Smart-Campus-Service-Center)

---

## 📌 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Project Structure](#-project-structure)
- [Data Structures & Complexity](#-data-structures--complexity)
- [Getting Started](#-getting-started)
- [Usage](#-usage)
- [How Undo Works](#-how-undo-works)
- [Input Validation](#-input-validation)
- [Known Limitations](#-known-limitations)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🔎 Overview

Students submit service requests (e.g. transcript, certificate, registration issue). The center handles two kinds of requests:

- **Normal requests** are served in **first-in, first-out (FIFO)** order.
- **Priority requests** are served by **priority level** (1 = highest, 5 = lowest). Requests with equal priority are served in arrival order.

Every add/process action is logged in a history stack so the **last operation can be undone**. A separate **Deque** can be managed from its own sub-menu.

---

## ✨ Features

- Add and process **normal** requests (FIFO queue)
- Add and process **priority** requests (priority 1–5, ties broken by arrival order)
- **Undo** the last operation (add or process, normal or priority)
- View the **last operation** performed
- **Deque management**: add/remove at both ends, peek front and rear, display, and size
- **System statistics**: waiting requests, deque size, history size, and processed counts
- **Unique ID enforcement** across both queues
- Robust input validation and friendly error messages

---

## 📂 Project Structure

```
.
└── app/
    ├── Main.java              # Console UI, menus, and undo logic
    ├── ServiceRequest.java    # Request model (ID, student, type, priority, description)
    ├── Operation.java         # A logged operation (type + request) for undo
    ├── MyQueue.java           # Linked-list FIFO queue
    ├── MyPriorityQueue.java   # Sorted linked-list priority queue
    ├── MyDeque.java           # Circular-array double-ended queue
    └── MyStack.java           # Array-based stack (operation history)
```

| Class | Responsibility |
|-------|----------------|
| `ServiceRequest` | Holds request data plus an `arrivalOrder` number used to break priority ties (FIFO). |
| `Operation` | Records an operation type (`ADD_NORMAL`, `PROCESS_NORMAL`, `ADD_PRIORITY`, `PROCESS_PRIORITY`) with its request. |
| `MyQueue` | Singly linked list with head/tail pointers. Also supports `addFirst` and `removeLast` for undo. |
| `MyPriorityQueue` | Singly linked list kept sorted by priority, then arrival order. Supports `removeById` for undo. |
| `MyDeque` | Fixed-capacity circular array with O(1) operations at both ends. |
| `MyStack` | Fixed-capacity array stack storing the operation history. |
| `Main` | Menus, input handling, statistics, and undo dispatch. |

---

## 🧠 Data Structures & Complexity

| Structure | Implementation | Key operations |
|-----------|----------------|----------------|
| Queue | Linked list (head + tail) | `enqueue` O(1), `dequeue` O(1), `peek` O(1) |
| Priority Queue | Sorted linked list | `insert` O(n), `extractNext` O(1), `peek` O(1) |
| Deque | Circular array (capacity 10) | `addFront/Rear` O(1), `removeFront/Rear` O(1) |
| Stack | Array (capacity 100) | `push` O(1), `pop` O(1), `peek` O(1) |

Undo-only helpers: `MyQueue.removeLast()` is O(n), and `MyPriorityQueue.removeById()` is O(n).

---

## 🚀 Getting Started

### Prerequisites

- **JDK 8** or later (check with `java -version`)

### Compile

```bash
javac -d out app/*.java
```

### Run

```bash
java -cp out app.Main
```

---

## 🖥 Usage

### Main menu

```
======= CAMPUS SERVICE CENTER =======
1. Add New Normal Request
2. Process Normal Request
3. Display Normal Requests
4. Add Priority Request
5. Process Priority Request
6. Manage Deque
7. Undo Last Operation
8. Display Last Operation
9. Display System Statistics
0. Exit
```

### Deque menu

```
--- DEQUE MENU ---
1. Add Front   2. Add Rear   3. Remove Front   4. Remove Rear
5. Show Front & Rear   6. Display All   7. Size   0. Back
```

### Example session

```
Choose: 4
Request ID: 101
Student Name: Ahmad
Service Type: Transcript
Priority (1 = highest ... 5 = lowest): 1
Description: Urgent transcript for scholarship
  Added: [ID: 101 | Student: Ahmad | Service: Transcript | Priority: 1 | Desc: Urgent transcript for scholarship]
```

> Sample output is illustrative.

---

## ↩️ How Undo Works

Each add/process action pushes an `Operation` onto the history stack. Undo pops the latest one and reverses it:

| Operation being undone | Reversal |
|------------------------|----------|
| Add normal request | Remove the last element of the normal queue |
| Process normal request | Put the request back at the **front** of the normal queue |
| Add priority request | Remove that request from the priority queue by ID |
| Process priority request | Re-insert the request (its original arrival order keeps its position) |

Processed counters are adjusted accordingly.

---

## ✅ Input Validation

- Numeric fields reject non-numeric input and re-prompt
- Request ID must be **positive** and **unique** across both queues
- Priority must be between **1 and 5**
- Text fields (name, service type, description) cannot be empty
- Full deque and empty structures are handled with clear messages
- A warning is shown if the history stack (100 operations) is full

---

## ⚠️ Known Limitations

- Deque operations are **not** recorded in the undo history.
- Requests added to the deque are not checked for ID uniqueness against the queues.
- The history stack holds at most 100 operations; when full, new operations still run but cannot be undone.
- All data is in memory and is lost when the program exits.

---

## 🗺 Roadmap

- [ ] Persist requests to a file (CSV/JSON)
- [ ] Redo support
- [ ] Search requests by ID or student name
- [ ] Unit tests with JUnit
- [ ] GUI version (JavaFX or Swing)

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

<p align="center">Made with ☕ and Java</p>
