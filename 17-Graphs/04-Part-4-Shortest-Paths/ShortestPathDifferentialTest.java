import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Dependency-free deterministic regression and differential tests for the
 * shortest-path implementations in this directory.
 *
 * Run from this directory:
 *   javac Dijkstra.java BellmanFord.java ShortestPathDifferentialTest.java
 *   java ShortestPathDifferentialTest
 */
public class ShortestPathDifferentialTest {
    private static final long INF = Long.MAX_VALUE / 4;
    private static int checks;

    public static void main(String[] args) {
        testDijkstraAgainstFloydWarshall();
        testBellmanFordOnNegativeEdgeDag();
        testBellmanFordNegativeCycleScope();
        testBoundaryContracts();
        System.out.println("PASS: " + checks + " shortest-path checks");
    }

    private static void testDijkstraAgainstFloydWarshall() {
        Random random = new Random(20261227L);
        for (int trial = 0; trial < 500; trial++) {
            int vertices = 1 + random.nextInt(8);
            List<List<Dijkstra.Edge>> graph = new ArrayList<>();
            int[][] weights = emptyMatrix(vertices);
            for (int i = 0; i < vertices; i++) {
                graph.add(new ArrayList<>());
            }

            // Directed multigraphs deliberately include zero weights,
            // self-loops and parallel edges.
            int edgeCount = random.nextInt(vertices * vertices * 2 + 1);
            for (int e = 0; e < edgeCount; e++) {
                int from = random.nextInt(vertices);
                int to = random.nextInt(vertices);
                int weight = random.nextInt(10);
                graph.get(from).add(new Dijkstra.Edge(to, weight));
                weights[from][to] = Math.min(weights[from][to], weight);
            }

            long[][] expected = floydWarshall(weights);
            for (int source = 0; source < vertices; source++) {
                long[] actual = Dijkstra.distances(graph, source);
                for (int target = 0; target < vertices; target++) {
                    long want = expected[source][target] == INF
                            ? Long.MAX_VALUE : expected[source][target];
                    assertEquals(want, actual[target],
                            "Dijkstra trial " + trial + ", " + source + " -> " + target);
                }
            }
        }
    }

    private static void testBellmanFordOnNegativeEdgeDag() {
        Random random = new Random(20261228L);
        for (int trial = 0; trial < 300; trial++) {
            int vertices = 1 + random.nextInt(8);
            List<int[]> edgeList = new ArrayList<>();
            int[][] weights = emptyMatrix(vertices);

            // Edges only go from lower to higher indices, so cycles are
            // impossible even when edge weights are negative.
            for (int from = 0; from < vertices; from++) {
                for (int to = from + 1; to < vertices; to++) {
                    if (random.nextBoolean()) {
                        int weight = random.nextInt(31) - 10;
                        edgeList.add(new int[]{from, to, weight});
                        weights[from][to] = Math.min(weights[from][to], weight);
                    }
                }
            }

            int[][] edges = edgeList.toArray(new int[0][]);
            long[][] expected = floydWarshall(weights);
            for (int source = 0; source < vertices; source++) {
                long[] actual = BellmanFord.run(vertices, edges, source);
                for (int target = 0; target < vertices; target++) {
                    long want = expected[source][target] == INF
                            ? Long.MAX_VALUE : expected[source][target];
                    assertEquals(want, actual[target],
                            "Bellman-Ford trial " + trial + ", " + source + " -> " + target);
                }
            }
        }
    }

    private static void testBellmanFordNegativeCycleScope() {
        int[][] reachableCycle = {
            {0, 1, 1}, {1, 2, -3}, {2, 0, 1}
        };
        expectIllegalArgument(
                () -> BellmanFord.run(3, reachableCycle, 0),
                "reachable negative cycle must be rejected");

        int[][] unreachableCycle = {
            {0, 1, 4}, {2, 3, -2}, {3, 2, -2}
        };
        long[] distances = BellmanFord.run(4, unreachableCycle, 0);
        assertEquals(0L, distances[0], "source distance");
        assertEquals(4L, distances[1], "reachable destination distance");
        assertEquals(Long.MAX_VALUE, distances[2], "unreachable cycle vertex");
        assertEquals(Long.MAX_VALUE, distances[3], "unreachable cycle vertex");
    }

    private static void testBoundaryContracts() {
        expectIllegalArgument(() -> Dijkstra.distances(null, 0), "null Dijkstra graph");
        expectIllegalArgument(() -> Dijkstra.distances(new ArrayList<>(), 0),
                "empty Dijkstra graph");
        expectIllegalArgument(() -> new Dijkstra.Edge(0, -1), "negative Dijkstra weight");
        expectIllegalArgument(() -> BellmanFord.run(0, new int[0][], 0),
                "zero-vertex Bellman-Ford graph");
        expectIllegalArgument(() -> BellmanFord.run(2, new int[][]{{0, 2, 1}}, 0),
                "out-of-range Bellman-Ford endpoint");
    }

    private static int[][] emptyMatrix(int vertices) {
        int[][] matrix = new int[vertices][vertices];
        for (int[] row : matrix) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        for (int i = 0; i < vertices; i++) {
            matrix[i][i] = 0;
        }
        return matrix;
    }

    private static long[][] floydWarshall(int[][] weights) {
        int vertices = weights.length;
        long[][] distance = new long[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                distance[i][j] = weights[i][j] == Integer.MAX_VALUE
                        ? INF : weights[i][j];
            }
        }
        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    if (distance[i][k] != INF && distance[k][j] != INF) {
                        distance[i][j] = Math.min(
                                distance[i][j], distance[i][k] + distance[k][j]);
                    }
                }
            }
        }
        return distance;
    }

    private static void assertEquals(long expected, long actual, String message) {
        checks++;
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectIllegalArgument(Runnable action, String message) {
        checks++;
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(message + ": expected IllegalArgumentException");
    }
}
