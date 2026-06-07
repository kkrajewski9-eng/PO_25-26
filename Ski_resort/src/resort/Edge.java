package resort;

public abstract class Edge {
    private int edgeNumber;
    private int startNode;
    private int endNode;
    private int rideTime;
    private int visitors;

    public Edge(int edgeNumber, int startNode, int endNode, int rideTime) {
        this.edgeNumber = edgeNumber;
        this.startNode = startNode;
        this.endNode = endNode;
        this.rideTime = rideTime;
        visitors = 0;
    }

    public int getEdgeNumber() {
        return edgeNumber;
    }
    public int getStartNode() {
        return startNode;
    }

    public int getEndNode() {
        return endNode;
    }

    public int getRideTime() {
        return rideTime;
    }

    public int getVisitors() {
        return visitors;
    }
    public void increaseVisitors() {
        visitors++;
    }

}
