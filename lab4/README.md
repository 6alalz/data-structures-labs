# Lab 4: Doubly and Circular Linked Lists

Builds a doubly linked list by hand with `DNode` (`lab4`), implements a `DoublyLinkedList` with head/tail/size (`push`, `find`, forward and backward traversal), and a `CircularDLL` where `tail.next == head` and `head.prev == tail` (`append`, forward/backward text output).

**Tech:** Java

## Run
```bash
javac -d out src/*.java
java -cp out lab4          # Part A: manual list
java -cp out LabTest_DLL   # self-check tester
```
