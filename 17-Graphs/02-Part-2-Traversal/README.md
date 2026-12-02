# Graph Traversal

BFS uses a queue and explores level by level. DFS explores a branch and backtracks.

## BFS worked trace

For edges (0,1), (0,2), (1,3), (2,4), start at 0:

| Removed | Newly enqueued | Queue after processing |
|---:|---|---|
| 0 | 1, 2 | [1, 2] |
| 1 | 3 | [2, 3] |
| 2 | 4 | [3, 4] |
| 3 | none | [4] |
| 4 | none | [] |

Mark a vertex visited when it is enqueued. This prevents two parents from adding the same vertex twice. The method returns the traversal list, which can be compared in tests without capturing console output.

## Implemented

- [x] BFS — BFS.java
- [x] Recursive DFS — DFS.java

Both take O(V + E) time and O(V) auxiliary space for adjacency-list graphs. A traversal from one start vertex visits only its reachable component.

## Practice

- [ ] Iterative DFS
- [ ] Connected components
- [ ] Flood fill
- [ ] Number of islands
- [ ] Clone graph
- [ ] Bipartite check
- [ ] Multi-source BFS
