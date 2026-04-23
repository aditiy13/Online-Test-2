# Concurrent Log Processing System

A Java multithreading application that processes multiple log files concurrently and generates a summarized activity report.

## Features

- **Multithreading**: Each log file is processed by a separate thread running concurrently
- **Thread Safety**: Uses `ConcurrentHashMap` and `AtomicInteger` for safe concurrent updates
- **Edge Case Handling**: Empty files, malformed lines, missing files, IO exceptions
- **OOP Design**: Proper encapsulation with private fields and public getters

## Project Structure

```
Java Test 2/
├── logs/
│   ├── log1.txt
│   ├── log2.txt
│   └── log3.txt
├── src/
│   ├── LogEntry.java
│   ├── ActivityAggregator.java
│   ├── LogProcessor.java
│   ├── ReportGenerator.java
│   └── LogProcessingSystem.java
└── report.txt
```

## How to Run

```powershell
cd "c:\Users\asus\Desktop\Java Test 2"
javac -d . src/*.java
java -cp . src.LogProcessingSystem
```

## Output

The report is generated at `report.txt`:

```
===== USER ACTIVITY REPORT =====
user123: 4 actions
user456: 3 actions
user789: 2 actions
```

## Classes

| Class | Purpose |
|-------|---------|
| `LogEntry` | Represents a single log record with timestamp, userId, action |
| `ActivityAggregator` | Thread-safe shared resource using ConcurrentHashMap + AtomicInteger |
| `LogProcessor` | Implements Runnable to process each file in a separate thread |
| `ReportGenerator` | Generates the final report file |
| `LogProcessingSystem` | Main orchestrator with multithreading logic |