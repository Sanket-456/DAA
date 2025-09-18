import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Edge1 {
    int a;
    int b;
    int weight;

    public Edge1(int a, int b, int weight) {
        this.a = a;
        this.b = b;
        this.weight = weight;
    }
}

public class PrimAlgorithm {

    public static List<Edge1> prim(List<Edge1> edges, int totalNodes) {
        Set<Integer> connected = new HashSet<>();
        connected.add(0);
        List<Edge1> tree = new ArrayList<>();

        while (connected.size() < totalNodes) {
            List<Edge1> possibleEdges = new ArrayList<>();

            for (Edge1 e : edges) {
                if ((connected.contains(e.a) && !connected.contains(e.b)) ||
                        (connected.contains(e.b) && !connected.contains(e.a))) {
                    possibleEdges.add(e);
                }
            }

            if (possibleEdges.isEmpty()) {
                break;
            }

            Edge1 minEdge = possibleEdges.get(0);
            for (Edge1 e : possibleEdges) {
                if (e.weight < minEdge.weight) {
                    minEdge = e;
                }
            }

            tree.add(minEdge);
            connected.add(minEdge.a);
            connected.add(minEdge.b);
        }

        return tree;
    }

    public static void main(String[] args) {
        List<Edge1> edges = new ArrayList<>();
        edges.add(new Edge1(0, 1, 4));
        edges.add(new Edge1(0, 2, 3));
        edges.add(new Edge1(1, 2, 1));
        edges.add(new Edge1(1, 3, 2));
        edges.add(new Edge1(2, 3, 4));

        int nodes = 4;
        List<Edge1> result = prim(edges, nodes);

        for (Edge1 edge : result) {
            System.out.println(edge.a + " - " + edge.b + " : " + edge.weight);
        }
    }
}
