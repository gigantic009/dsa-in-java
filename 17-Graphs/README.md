# Graphs — From Representation to Advanced Algorithms

## Prerequisites

Arrays, collections, queues, stacks, recursion and complexity.

## Vocabulary

Vertices, edges, directed/undirected, weighted/unweighted, degree, path, cycle and connected component.

## Learning sequence

1. [Representation](01-Part-1-Representation/README.md): adjacency list, matrix and edge list.
2. [Traversal](02-Part-2-Traversal/README.md): BFS, DFS, components, grids and reachability.
3. [Cycles and topological sort](03-Part-3-Cycles-and-Topological-Sort/README.md): directed/undirected cycle detection and DAG ordering.
4. [Shortest paths](04-Part-4-Shortest-Paths/README.md): BFS for unweighted, Dijkstra for nonnegative weights, Bellman-Ford for negative edges.
5. [MST and DSU](05-Part-5-MST-and-Disjoint-Set/README.md): union-find and Kruskal.

## Worked trace: BFS

For the undirected edges (0,1), (0,2), (1,3), (2,4), starting at 0 and visiting neighbors in stored order:

1. Queue [0]; mark 0 when enqueued.
2. Remove 0; enqueue 1 and 2.
3. Remove 1; enqueue 3.
4. Remove 2; enqueue 4.
5. Remove 3, then 4.

The traversal is [0, 1, 2, 3, 4]. BFS visits only the component reachable from the chosen start; run it again for unvisited vertices when all components are needed.

## Worked trace: Kahn's topological sort

For edges 0→1, 0→2, 1→3, 2→3, indegrees are [0,1,1,2]. Start with queue [0]. Removing 0 makes 1 and 2 ready; removing 1 reduces 3's indegree to 1; removing 2 reduces it to 0; then remove 3. One valid order is [0,1,2,3].

If fewer than V vertices are removed, a directed cycle remains. The Kahn implementation throws in that case. An empty graph has a valid empty topological order and returns an empty list.

## Algorithm selection

- **BFS:** shortest path by edge count in an unweighted graph.
- **DFS:** reachability, components, cycle detection and recursive structure.
- **Dijkstra:** shortest paths with nonnegative edge weights.
- **Bellman-Ford:** permits negative edges and detects a negative cycle reachable from the source.
- **Kruskal:** minimum spanning tree of a connected, undirected, weighted graph.

The adjacency-list examples use zero-based vertices. Validation rejects null rows, null neighbor entries and out-of-range vertices. For undirected cycle detection, edges must be represented symmetrically. Self-loops and parallel edges are supported by the builder.

## Complexity

Let V be vertices and E be edges.

| Algorithm | Time | Auxiliary space |
|---|---|---|
| Build adjacency list | O(V + E) | O(V + E) |
| BFS / DFS | O(V + E) | O(V) |
| Cycle detection | O(V + E) | O(V) |
| Kahn topological sort | O(V + E) | O(V) |
| Unweighted shortest path | O(V + E) | O(V) |
| Dijkstra with a lazy priority queue | O(V + E log(E + 1)) for multigraphs; O((V + E) log V) for simple graphs | O(V + E) worst case |
| Bellman-Ford | O(VE) | O(V) |
| Kruskal | O(E log E) | O(V + E) |

The Dijkstra implementation uses a lazy priority queue and accepts parallel edges. Each successful relaxation can add another queue entry, so a multigraph may hold O(E) entries. For a simple graph, E = O(V²), so log E = O(log V).\n\n## Checkpoint

- [ ] Build an adjacency list and identify directed vs undirected edges.
- [ ] Trace BFS queue contents and DFS recursion/stack state.
- [ ] Explain why a visited vertex is marked when enqueued.
- [ ] Distinguish a DAG's valid empty order from a cycle.
- [ ] Choose Dijkstra or Bellman-Ford from the weight constraints.
- [ ] Explain why Kruskal requires a connected undirected graph for a spanning tree.
