/**
 * Represents a directed edge in the graph.
 */
public class edge {
    int src;
    int nbr;
    int wt;

    public edge(int src, int nbr, int wt) {
        this.src = src;
        this.nbr = nbr;
        this.wt = wt;
    }
}
