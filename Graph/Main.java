import java.util.ArrayList;

public class Main {
    public static boolean hasPath(ArrayList<edge>[] graph, int src, int dest, boolean[] visited) {
        if (src == dest) {
            return true;
        }

        visited[src] = true;
        for (edge e : graph[src]) {
            if (!visited[e.nbr]) {
                if (hasPath(graph, e.nbr, dest, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void createGraph(ArrayList<edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        addEdge(graph, 0, 1, 1);
        addEdge(graph, 0, 3, 1);
        addEdge(graph, 1, 2, 1);
        addEdge(graph, 1, 4, 1);
        addEdge(graph, 2, 5, 1);
        addEdge(graph, 3, 4, 1);
        addEdge(graph, 4, 5, 1);
        addEdge(graph, 4, 6, 1);
        addEdge(graph, 5, 6, 1);
    }

    private static void addEdge(ArrayList<edge>[] graph, int src, int nbr, int wt) {
        graph[src].add(new edge(src, nbr, wt));
        graph[nbr].add(new edge(nbr, src, wt));
    }

    public static void main(String[] args) {
        int v = 7;
        ArrayList<edge>[] graph = new ArrayList[v];
        createGraph(graph);
        boolean[] visited = new boolean[v];
        int src = 0;
        int dest = 6;
        boolean ans = hasPath(graph, src, dest, visited);
        System.out.println("Path exists from " + src + " to " + dest + " : " + ans);
    }
}
