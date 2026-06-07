package resort;

import java.util.Arrays;

public class Node {
    private int altitude;
    private int x, y;
    private boolean basecamp;
    private int[] lifts = new int[1];
    private int[] slopes = new int[1];
    private int liftsNumber;
    private int liftsSize;
    private int slopesNumber;
    private int slopesSize;

    public Node(int altitude, int x, int y, boolean type) {
        this.altitude = altitude;
        this.x = x;
        this.y = y;
        basecamp = type;
        liftsNumber = 0;
        slopesNumber = 0;
        slopesSize = 1;
        liftsSize = 1;
    }
    public int getAltitude() {
        return altitude;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public boolean isBasecamp() {
            return basecamp;
    }

    public int getNumberOfLifts() {
        return liftsNumber;
    }
    public int getNumberOfSlopes() {
        return slopesNumber;
    }
    public int getLiftNumber(int index) {
        return lifts[index];
    }
    public int getSlopeNumber(int index) {
            return slopes[index];
    }

    // When we add lifts and slopes it is like adding an edge to the graph

    public void addLift(Chairlift chairLift) {
        if(liftsSize == liftsNumber) {
            lifts = Arrays.copyOf(lifts, liftsSize * 2);
            liftsSize *= 2;
        }
        lifts[liftsNumber++] = chairLift.getEdgeNumber();
    }
    public void addSlope(Slope slope) {
        if(slopesSize == slopesNumber) {
            slopes = Arrays.copyOf(slopes, slopesSize * 2);
            slopesSize *= 2;
        }
        slopes[slopesNumber++] = slope.getEdgeNumber();
    }
}
