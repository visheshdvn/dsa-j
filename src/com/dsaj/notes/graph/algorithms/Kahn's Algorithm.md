# Kahn's Algorithm

**BFS-based Topological Sort** (and cycle detection) for **Directed Graphs**.

---

## Core Idea

In a DAG (Directed Acyclic Graph), at least one vertex always has **in-degree `0`** (no prerequisites).  
Repeatedly take a vertex with in-degree `0`, add it to the topological order, and "remove" its outgoing edges by decrementing the in-degree of its neighbors. Whenever a neighbor's in-degree drops to `0`, enqueue it.

---

## Steps

1. Compute `inDegree[v]` for all vertices `0..V-1`.
2. Push all vertices with `inDegree[v] == 0` into a queue.
3. While the queue is not empty:
   - Pop `u` and append it to `topoOrder`.
   - For each neighbor `v` of `u`:
     - Decrement `inDegree[v]`.
     - If `inDegree[v] == 0`, push `v` into the queue.
4. **Cycle Check**:
   - If `topoOrder.size() == V` → valid topological ordering.
   - If `topoOrder.size() < V` → **cycle exists** (no topological ordering possible).

---

## Pseudocode

```text
kahnTopoSort(V, adj):
    inDegree = array of size V initialized to 0
    for u in 0..V-1:
        for v in adj[u]:
            inDegree[v] += 1

    queue = empty queue
    for v in 0..V-1:
        if inDegree[v] == 0:
            queue.push(v)

    topoOrder = []
    while queue is not empty:
        u = queue.pop()
        topoOrder.append(u)

        for v in adj[u]:
            inDegree[v] -= 1
            if inDegree[v] == 0:
                queue.push(v)

    if len(topoOrder) < V:
        return "Cycle detected"
    return topoOrder
```

---

## Complexity

| Metric | Complexity | Notes |
| :--- | :--- | :--- |
| **Time** | `O(V + E)` | Every vertex is enqueued/dequeued at most once; every edge is processed once. |
| **Space** | `O(V)` | `inDegree` array, queue, and output list (excluding adjacency list). |

---

## Quick Revision Notes

- **Why cycles are caught**: Every vertex in a cycle (and any vertex dependent on a cycle) never reaches `inDegree == 0`, so it is never enqueued.
- **No `visited` array needed**: A vertex is only enqueued when its `inDegree` transitions from `1` to `0`, guaranteeing it is processed at most once.
- **Disconnected graphs**: Handled automatically because all initial `inDegree == 0` vertices across all components are enqueued upfront.
- **Non-uniqueness**: Valid topological orders are usually not unique. For the **lexicographically smallest** order, swap the queue for a **min-heap** (`O((V + E) log V)`).
- **Typical use cases**: Course/task scheduling, build dependency resolution, package managers, directed cycle detection.
