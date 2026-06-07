package resort;

public class Chairlift extends Edge {
    private final int chairSize;
    private final int lapDuration;
    private ChairliftQueue queue;
    private int visitors;

    public Chairlift(int edgeNumber, int startNode, int endNode, int rideTime, int chairSize, int lapDuration) {
        super(edgeNumber, startNode, endNode, rideTime);
        this.chairSize = chairSize;
        this.lapDuration = lapDuration;
        this.queue = new ChairliftQueue();
        visitors = 0;
    }

    @Override
    public int getEdgeNumber() {
        return super.getEdgeNumber();
    }

    @Override
    public int getStartNode() {
        return super.getStartNode();
    }

    @Override
    public int getEndNode() {
        return super.getEndNode();
    }

    @Override
    public int getRideTime() {
        return super.getRideTime();
    }

    public int getLapDuration() {
        return lapDuration;
    }

    public int getChairSize() {
        return chairSize;
    }

    public void enterQueue(int skierId, int time) {
        queue.addSkier(skierId, time);
    }

    // We take first k passengers who can fit on one chairlift
    public int[] getChairliftPassengers() {
        int taken = 0;
        int[] passengers = new int[chairSize];

        while(taken < chairSize && !queue.isEmpty()) {
            passengers[taken++] = queue.getFirstSkier();
        }

        return java.util.Arrays.copyOf(passengers, taken);
    }
}
