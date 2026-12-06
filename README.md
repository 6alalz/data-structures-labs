# Data Structures Labs (Java)

Lab work for an undergraduate Data Structures course, written in Java. Each lab is in its own folder with a short README.

| Lab | Topic |
|-----|-------|
| [lab1](lab1) | Arrays and `java.util.Vector` |
| [lab2](lab2) | Empirical running-time analysis |
| [lab3](lab3) | Singly linked list |
| [lab4](lab4) | Doubly and circular doubly linked lists |
| [lab5](lab5) | Binary search tree |
| [lab6](lab6) | Stacks (array and linked) and applications |
| [lab7](lab7) | Priority queue / binary min-heap |
| [lab8](lab8) | Queues (shift array and circular array) and applications |

## Requirements
- JDK 17 or newer

## Running a lab
All classes are in the default package, so from inside a lab folder:

```bash
javac -d out src/*.java
java -cp out <ClassName>
```

Labs 3–8 include a `LabTest*` self-check tester that prints PASS/FAIL for each method.

## Note
Node classes (`Node`, `DNode`, `TNode`, `SNode`), the `LabTest*` testers, and the starter skeletons were provided as part of the course material. The method implementations are my own work.
