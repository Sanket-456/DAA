import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Edge {
    int a;
    int b;
    int weight;

    public Edge(int a, int b, int weight) {
        this.a = a;
        this.b = b;
        this.weight = weight;
    }
}

public class KruskalAlgorithm {

    public static int find(int[] parent, int node) {
        if (parent[node] != node) {
            parent[node] = find(parent, parent[node]);
        }
        return parent[node];
    }

    public static void join(int[] parent, int[] rank, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);

        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }

    public static List<Edge1> kruskal(List<Edge1> edges, int totalNodes) {
        // Sort edges by weight
        Collections.sort(edges, Comparator.comparingInt(e -> e.weight));

        int[] parent = new int[totalNodes];
        int[] rank = new int[totalNodes];
        List<Edge1> tree = new ArrayList<>();

        // Initialize parent and rank
        for (int i = 0; i < totalNodes; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for (Edge1 edge : edges) {
            if (find(parent, edge.a) != find(parent, edge.b)) {
                tree.add(edge);
                join(parent, rank, edge.a, edge.b);
            }
        }

        return tree;
    }

    public static void main(String[] args) {
        List<Edge1> edges = new ArrayList<>();
        edges.add(new Edge1(0, 1, 10));
        edges.add(new Edge1(0, 2, 6));
        edges.add(new Edge1(0, 3, 5));
        edges.add(new Edge1(1, 3, 15));
        edges.add(new Edge1(2, 3, 4));

        int nodes = 4;
        List<Edge1> result = kruskal(edges, nodes);

        for (Edge1 edge : result) {
            System.out.println(edge.a + " - " + edge.b + " : " + edge.weight);
        }
    }
}
