## 📌 LRU Cache — Requirements & Design

### Problem Statement
Design and implement a **Least Recently Used (LRU) Cache** that stores key–value pairs with a fixed capacity.  
When the cache reaches its capacity, it must evict the **least recently used** item.

The cache must support the following operations in **O(1) time complexity**.

---

## 🔧 Functional Requirements

### 1. `get(key)`
- Returns the value associated with the key if it exists.
- Returns `-1` if the key does not exist.
- Marks the accessed key as **most recently used**.

---

### 2. `put(key, value)`
- Inserts a new key–value pair into the cache.
- Updates the value if the key already exists.
- Marks the key as **most recently used**.
- If the cache is full, removes the **least recently used** entry before inserting.

---

## ⚙️ Non-Functional Requirements

- Both `get` and `put` operations must run in **O(1)** time.
- The cache must maintain the order of usage.
- The design should be extensible to support generic key–value types.
- No external libraries or frameworks should be used.

---

## 🧠 Design Approach

To achieve constant-time operations, the cache combines two data structures:

### 1. HashMap
- Provides **O(1)** access to cache entries by key.
- Stores references to nodes in the linked list.

### 2. Doubly Linked List
- Maintains the order of usage.
- The **head** represents the most recently used entry.
- The **tail** represents the least recently used entry.
- Allows **O(1)** insertion, deletion, and movement of nodes.

---

## 🔄 Operation Behavior

### `get(key)`
1. Lookup the key in the HashMap.
2. If found:
   - Move the corresponding node to the head of the list.
   - Return the value.
3. If not found:
   - Return `-1`.

---

### `put(key, value)`
1. Check if the key already exists:
   - If yes, update its value and move it to the head.
2. If the key is new:
   - If the cache is at capacity:
     - Remove the tail node (least recently used).
     - Remove the corresponding entry from the HashMap.
   - Insert the new entry at the head.
   - Add the entry to the HashMap.

---

## ⏱ Time Complexity

| Operation | Time Complexity |
|---------|----------------|
| `get` | O(1) |
| `put` | O(1) |
| Eviction | O(1) |

---

## 📦 Space Complexity

- O(N), where N is the cache capacity.
- Space is used by the HashMap and the doubly linked list.

---

## 🔒 Design Invariants

- The head of the list is always the most recently used entry.
- The tail of the list is always the least recently used entry.
- Every cache entry exists in both the HashMap and the linked list.
- HashMap entries always reference valid linked list nodes.

---

## 🚫 Out of Scope

- Thread safety
- Time-based eviction (TTL)
- Persistence
- Framework or library shortcuts
