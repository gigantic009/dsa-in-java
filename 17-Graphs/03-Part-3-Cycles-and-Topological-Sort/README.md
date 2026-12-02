# Cycles & Topological Sort

Cycle detection differs for directed and undirected graphs. Topological ordering is defined only for directed acyclic graphs (DAGs).

## Kahn's algorithm worked trace

For 0→1, 0→2, 1→3, 2→3:

- Initial indegrees: [0, 1, 1, 2].
- Start queue: [0].
- Remove 0; vertices 1 and 2 reach indegree zero.
- Remove 1; vertex 3 has indegree 1.
- Remove 2; vertex 3 reaches indegree zero.
- Remove 3; output is [0, 1, 2, 3].

If the algorithm removes fewer than V vertices, some directed cycle remains.

## Implemented

- [x] Undirected cycle detection — CycleDetectionUndirected.java
- [x] Directed cycle detection — DirectedCycleDetection.java
- [x] Topological sort (DFS) — TopologicalSort.java
- [x] Kahn's algorithm — KahnTopologicalSort.java

All run in O(V + E) time using adjacency lists and O(V) auxiliary space.

## KahnTopologicalSort contract

The method returns a complete order for a DAG and throws IllegalArgumentException when a directed cycle prevents a complete order. An empty graph is a valid DAG and returns an empty list; an empty list is therefore not used as an error signal.

The DFS implementation also throws when it detects a cycle. A topological order is not necessarily unique.

## Practice

- [ ] Course Schedule
- [ ] Course Schedule II
- [ ] Alien Dictionary
- [ ] DFS topological sort by hand
