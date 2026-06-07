package resort;

public class SkiResort {
    private final Node[] nodes;
    private final Chairlift[] lifts;
    private final Slope[] slopes;
    private final Skier[] skiers;

    public SkiResort(Node[] nodes, Slope[] slopes, Chairlift[] lifts, Skier[] skiers) {
        this.nodes = nodes;
        this.slopes = slopes;
        this.lifts = lifts;
        this.skiers = skiers;
    }

    public Node getNode(int id) {
        return nodes[id];
    }
    public Slope getSlope(int id) {
        return slopes[id];
    }
    public Chairlift getChairlift(int id) {
        return lifts[id];
    }
    public  Skier getSkier(int id) {
        return skiers[id];
    }
    public int getLiftsNumber() {
        return lifts.length;
    }
    public int getSlopesNumber() {
        return slopes.length;
    }
}
