# Shortest Paths

Choose the algorithm from the edge-weight contract:

- **Unweighted graph:** BFS gives shortest paths by edge count.
- **Nonnegative weights:** Dijkstra.
- **Negative weights:** Bellman-Ford; it also detects negative cycles reachable from the source.
- **All-pairs:** Floyd-Warshall (practice item).

## Dijkstra worked trace

For directed weighted edges 0→1 (4), 0→2 (1), 2→1 (2), 1→3 (1), 2→3 (5), start at 0:

| Step | Settled vertex | Distance array after relaxations |
|---:|---:|---|
| Start | — | [0, ∞, ∞, ∞] |
| 1 | 0 | [0, 4, 1, ∞] |
| 2 | 2 | [0, 3, 1, 6] |
| 3 | 1 | [0, 3, 1, 4] |
| 4 | 3 | [0, 3, 1, 4] |

The shortest distances are [0, 3, 1, 4]. Dijkstra is not valid with a negative edge: once a vertex is settled, the algorithm assumes no later route can improve it.

The implementation uses a lazy priority queue: when a shorter distance is found, it inserts a new entry rather than decreasing a key in place. Old entries are skipped when removed. Parallel edges are allowed, so the queue can contain O(E) entries. The general multigraph bound is O(V + E log(E + 1)) time and O(V + E) space; for simple graphs, this becomes O((V + E) log V).

## Bellman-Ford worked trace

For edges 0→1 (4), 0→2 (5), 1→2 (-2), 2→3 (3), start at 0. After relaxation passes, the distances become [0, 4, 2, 5]. A reachable negative cycle would allow a distance to keep decreasing after V-1 passes; the implementation detects that condition.

Bellman-Ford supports negative edge weights but only reports negative cycles reachable from the chosen source.

## Implemented

- [x] Unweighted BFS distances — UnweightedShortestPath.java
- [x] Dijkstra — Dijkstra.java (rejects negative weights)
- [x] Bellman-Ford — BellmanFord.java

## Complexity

| Algorithm | Time | Auxiliary space |
|---|---|---|
| Unweighted BFS | O(V + E) | O(V) |
| Dijkstra (lazy queue, multigraph) | O(V + E log(E + 1)) | O(V + E) |
| Bellman-Ford | O(VE) | O(V) |

## Practice

- [ ] Floyd-Warshall
- [ ] DAG shortest path
- [ ] Cheapest Flights with K Stops
- [ ] Network Delay Time
- [ ] Minimum Effort Path

## Checkpoint

State why Dijkstra needs nonnegative weights, explain why stale queue entries are skipped, and distinguish a negative edge from a reachable negative cycle.
