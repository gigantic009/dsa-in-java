# Choosing a Graph Algorithm: A Shortest-Path Decision Guide

A graph problem is not automatically a BFS problem. Choose from edge weights, graph structure, query count, and required output. This is a decision aid, not a substitute for checking algorithm preconditions.

## 1. Read the constraints first

Record whether edges are directed, whether weights are absent/equal/0-1/non-negative/possibly negative, whether the graph is a DAG, whether queries are single-source or all-pairs, whether the graph changes, and whether a path or only distances are required.

## 2. Decision table

| Input property | Candidate | Typical time | Essential condition |
|---|---|---:|---|
| Unweighted edges (each hop costs 1) | BFS | O(V + E) | Mark discovered when enqueuing |
| Weights only 0 or 1 | 0–1 BFS | O(V + E) | Deque: zero relaxations to front, one relaxations to back |
| All weights non-negative | Dijkstra + binary heap | O((V + E) log V) | Skip stale entries; negative edges invalidate the guarantee |
| DAG; weights may be negative | Topological relaxation | O(V + E) | Directed acyclic graph required |
| General graph with negative edges | Bellman–Ford | O(VE) | Extra pass detects source-reachable negative cycles |
| Small graph; all-pairs distances | Floyd–Warshall | O(V^3) | Guard INF arithmetic; finite shortest paths require no negative cycle on the relevant route |

The first four rows assume adjacency lists and a binary heap for Dijkstra. State and output requirements can add memory costs.

## 3. Why the algorithms work

### BFS
BFS explores vertices in nondecreasing hop count. Since every edge has equal cost, first discovery gives the minimum number of edges. Mark a vertex when enqueuing it; otherwise multiple parents can enqueue it repeatedly.

### 0–1 BFS
Push a relaxation through a zero-weight edge to the deque front and a one-weight edge to the back. This ordering supports weights in {0, 1}; it does not generalize to arbitrary non-negative weights.

### Dijkstra
With non-negative weights, removing the smallest tentative distance finalizes that distance. Java PriorityQueue has no decrease-key operation: insert an improved pair and skip stale pairs when popped. Use long if path sums may exceed int.

### DAG shortest paths
Process vertices in topological order and relax outgoing edges. Every predecessor is handled before its successor, so one pass suffices, even with negative weights. A directed cycle invalidates this method.

### Bellman–Ford
Relax every edge up to V-1 times: a shortest simple path has at most V-1 edges. If a further relaxation is possible from a source-reachable vertex, a reachable negative cycle exists. An unreachable negative cycle does not affect that source's distances.

### Floyd–Warshall
For each intermediate vertex k, update dist[i][j] using dist[i][k] + dist[k][j]. Guard INF additions to prevent overflow and fake paths.

A finite shortest-path answer exists for every reachable pair only when the graph has no negative-weight cycle. After the usual updates, a negative diagonal entry (dist[k][k] < 0) identifies a vertex that can participate in a negative cycle. A pair (i, j) has no finite minimum when i can reach such a k and k can reach j; its route can loop around the negative cycle arbitrarily many times and keep reducing its weight. A basic Floyd–Warshall distance matrix does not automatically convert every such affected entry to negative infinity, so either state the no-negative-cycle precondition or explicitly mark affected pairs.

## 4. Java-specific hazards

- Prefer ArrayDeque for ordinary BFS queues; avoid legacy Stack.
- Use a small immutable state type for priority-queue entries.
- Compare distances with Long.compare, not subtraction; subtraction can overflow.
- Use long when maximum path sums may exceed int.
- Choose an INF sentinel with headroom and guard additions.
- In Dijkstra, compare a popped distance with the current best distance to skip stale entries.
- For multi-source BFS, initialize every source at distance zero before traversal.
- If reconstructing a path, update predecessor state only when the corresponding distance improves.

## 5. Practice ladder

Solve in order and state the algorithm's precondition before coding.

1. [01 Matrix — LeetCode 542](https://leetcode.com/problems/01-matrix/) — multi-source BFS.
2. [Network Delay Time — LeetCode 743](https://leetcode.com/problems/network-delay-time/) — Dijkstra with non-negative weights.
3. [Path With Minimum Effort — LeetCode 1631](https://leetcode.com/problems/path-with-minimum-effort/) — minimax path cost with Dijkstra-style relaxation.
4. [Shortest Path in Binary Matrix — LeetCode 1091](https://leetcode.com/problems/shortest-path-in-binary-matrix/) — BFS on an implicit grid graph.
5. [Cheapest Flights Within K Stops — LeetCode 787](https://leetcode.com/problems/cheapest-flights-within-k-stops/) — bounded-edge relaxation / state-aware shortest path; ordinary single-distance Dijkstra reasoning needs care.
6. [Find the City With the Smallest Number of Neighbors at a Threshold Distance — LeetCode 1334](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) — compare repeated Dijkstra and Floyd–Warshall.

## 6. Submission self-check

- [ ] I identified the weight model.
- [ ] I checked direction and any DAG guarantee.
- [ ] My visited/finalized rule matches the algorithm's proof.
- [ ] I handled unreachable vertices and disconnected components.
- [ ] I considered overflow in distance addition and heap comparison.
- [ ] I understand when a negative cycle affects the requested source.
- [ ] I tested one vertex, parallel edges, disconnected components, and a counterexample to a tempting wrong algorithm.
- [ ] If a path is requested, I tested predecessor reconstruction as well as distance.

## Sources and scope

Explanations here are original; problem statements and editorials are not reproduced. Interview-frequency articles are practice-selection aids, not evidence that a particular employer will ask a particular problem.

- [DSA Tracker, topic distribution updated 5 Dec 2026](https://dsatracker.tech/blog/most-important-dsa-topics-for-interviews) — a curated set's distribution, not universal hiring statistics.
- [Masai, DSA patterns and 40 practice problems](https://www.masaischool.com/resources/dsa-interview-questions) — explicitly notes that companies do not publish their question banks.
- [CoderPad, State of Tech Hiring 2026](https://coderpad.io/survey-reports/coderpad-state-of-tech-hiring-2026/) — survey evidence across algorithmic, real-world, design, debugging and code-review exercises; not a prediction for an individual interview.
- [CP-Algorithms, Finding a negative cycle](https://cp-algorithms.com/graph/finding-negative-cycle-in-graph.html) — explains Floyd–Warshall detection and pairs affected by a negative cycle.
