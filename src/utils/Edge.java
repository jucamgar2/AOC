package utils;

public class Edge {
    private Node from;
    private Node to;
    private String label;

    public Edge(Node from, Node to, String label) {
        this.from = from;
        this.to = to;
        this.label = label;
    }

    public Node getFrom() {
        return from;
    }

    public Node getTo() {
        return to;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return from + " --(" + label + ")--> " + to;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Edge other)) {
            return false;
        }
        return (from.equals(other.from) && to.equals(other.to)) || (from.equals(other.to) && to.equals(other.from));
    }

    @Override
    public int hashCode() {
        return from.hashCode() ^ to.hashCode();
    }

}
