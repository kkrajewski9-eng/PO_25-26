package resort;

public class Slope extends Edge{
    private int difficulty;
    private double slopeAppeal;
    private double slopeResistance;

    public Slope(int edgeNumber, int startNode, int endNode, int rideTime, int difficulty, double slopeAppeal, double slopeResistance) {
        super(edgeNumber, startNode, endNode, rideTime);
        this.difficulty = difficulty;
        this.slopeAppeal = slopeAppeal;
        this.slopeResistance = slopeResistance;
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

    public int getDifficulty() {
        return difficulty;
    }

    public double getSlopeAppeal() {
        return slopeAppeal;
    }

    public double getSlopeResistance() {
        return slopeResistance;
    }
}
