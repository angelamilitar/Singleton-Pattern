# 🏢 Pag-IBIG Centralized Queuing System

## 🧾 Problem Statement
The **Pag-IBIG office** implements a centralized queuing system for three help desk stations.  
Individuals visiting the office obtain a queue number from this centralized system.  
Additionally, there's an **online monitoring system** that displays the current queued number in real-time for individuals monitoring the queue remotely.

Each help desk station has an option to **reset the queuing number** based on an inputted number, allowing flexibility in managing the queue during specific situations, such as reorganization or technical issues.

This queuing system ensures a single centralized queue number for all help desk stations, while the reset option offers control and adjustment in exceptional circumstances.

This approach aims to maintain an organized queuing process for individuals visiting the office and provides flexibility to handle queue adjustments as needed.

---

## 🧩 UML Diagram
![alt text](image-1.png)

---

## 📚 Class Explanations

### **QueueManager**
- Maintains a single centralized queue number.
- Implements the **Singleton pattern** to ensure all help desks share the same queue.
- **Methods:**
  - `nextNumber()` – Generates the next queue number.
  - `resetNumber(int n)` – Resets the queue to a specific number.
  - `getCurrentNumber()` – Returns the current queue number.

### **HelpDeskStation**
- Represents an individual help desk counter.
- Uses the shared `QueueManager` to serve the next customer.
- Can reset the queue when needed.

### **OnlineMonitor**
- Displays the current queue number in real time.
- Updates automatically whenever the queue changes.

### **Main**
- Entry point of the program.
- Simulates multiple help desk stations serving and resetting queues.

---

## ⚙️ Run Instructions

1. **Compile all Java files:**
   ```bash
   javac src/main/java/ph/pagibig/*.java -d out
