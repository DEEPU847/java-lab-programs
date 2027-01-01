# Java stack and heap trace

Compile and run from this folder:

```powershell
javac MemoryTraceDemo.java
java MemoryTraceDemo
```

Expected output:

```text
Asha lives in Pune
Ravi lives in Pune
Student count: 2
Both students share the same Address object: true
```

## Trace at the end of `main`'s allocations

The JVM has a `main` stack frame with local variables. A local variable that holds an object is a reference; the object itself is on the heap.

```text
main stack frame                 heap (conceptual)
----------------                 -----------------
args ──────────────────────────> String[] argument array
sharedAddress ─────────────────> Address { city ─────> String "Pune" }
first ─────────────────────────> Student { name ─────> String "Asha"
                                          address ────┐ }
second ────────────────────────> Student { name ─────> String "Ravi"
                                          address ────┴─> same Address }
studentCount = 2
```

- `sharedAddress`, `first`, `second`, and `studentCount` are local variables in the `main` frame. The first three hold references; `studentCount` holds a primitive `int` value.
- `new Address(...)` creates one `Address` object on the heap. Each `new Student(...)` creates a separate `Student` object on the heap.
- Both students' `address` fields refer to the same `Address`, which is why the identity comparison prints `true`.
- The `String` values shown are objects too. String literals may be shared through the JVM's string pool; this diagram leaves the pool and object-layout details out.
- This is a conceptual model: Java does not expose fixed stack slots, object addresses, or exact per-object memory sizes. Those details depend on the JVM and runtime optimizations.

When `main` returns, its stack frame is removed. Heap objects that are no longer reachable can later be reclaimed by garbage collection.
