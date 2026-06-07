package resort;

import utils.Utils;
import utils.Formulas;

public class Skier {
    private int startNodeId;
    private int skierId;
    private int skillLevel;
    private double difficultyRatio;
    private double slopeConditionRatio;
    private double spontaneity;
    private boolean isTracked;

    public Skier(int skierId, int startNodeId, int skillLevel, double difficultyRatio,
                 double slopeConditionRatio, double spontaneity, boolean isTracked) {
        this.skierId = skierId;
        this.startNodeId = startNodeId;
        this.skillLevel = skillLevel;
        this.difficultyRatio = difficultyRatio;
        this.slopeConditionRatio = slopeConditionRatio;
        this.spontaneity = spontaneity;
        this.isTracked = isTracked;
    }

    public int getStartNodeId() {
        return startNodeId;
    }

    public int getSkierId() {
        return skierId;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    public double getDifficultyRatio() {
        return difficultyRatio;
    }

    public double getSlopeConditionRatio() {
        return slopeConditionRatio;
    }

    public double getSpontaneity() {
        return spontaneity;
    }

    public boolean isTracked() {
        return isTracked;
    }

    public Edge findNextMove(int nodeId, SkiResort resort) {
        Node node = resort.getNode(nodeId);

        // If we choose the step randomly
        if(Utils.isSpontaneus(this.spontaneity)) {
            int totalOptions = node.getNumberOfSlopes() + node.getNumberOfLifts();
            int randomChoice = Utils.getRandomChoice(totalOptions);
            if(randomChoice < node.getNumberOfSlopes()) {
                return resort.getSlope(node.getSlopeNumber(randomChoice));
            }
            int liftIndex = randomChoice - node.getNumberOfSlopes();
            return resort.getChairlift(node.getLiftNumber(liftIndex));
        }

        double currentScore = 0;
        double bestScore = -1.0;
        Slope chosenSlope = null;
        Chairlift chosenLift = null;

        // Let's consider slopes from this node.
        for(int i = 0; i < node.getNumberOfSlopes(); i++) {
            Slope curSlope = resort.getSlope(node.getSlopeNumber(i));

            currentScore = Formulas.totalAppeal(
                    curSlope.getDifficulty(),
                    this.skillLevel,
                    curSlope.getSlopeResistance(),
                    curSlope.getSlopeAppeal(),
                    curSlope.getVisitors(),
                    this.difficultyRatio,
                    this.slopeConditionRatio
            );

            if(currentScore > bestScore) {
                chosenSlope = curSlope;
                bestScore = currentScore;
            }
        }
        double slopeBest = bestScore;

        // Now we consider remote slopes.
        for(int j = 0; j < node.getNumberOfLifts(); j++) {
            Chairlift lift = resort.getChairlift(node.getLiftNumber(j));
            Node upperNode = resort.getNode(lift.getEndNode());

            for (int i = 0; i < upperNode.getNumberOfSlopes(); i++) {
                Slope curSlope = resort.getSlope(upperNode.getSlopeNumber(i));

                currentScore = Formulas.totalAppeal(
                        curSlope.getDifficulty(),
                        this.skillLevel,
                        curSlope.getSlopeResistance(),
                        curSlope.getSlopeAppeal(),
                        curSlope.getVisitors(),
                        this.difficultyRatio,
                        this.slopeConditionRatio
                );

                if (currentScore > bestScore) {
                    chosenLift = lift;
                    bestScore = currentScore;
                }
            }
        }
        if(bestScore > slopeBest && chosenLift != null)
            return chosenLift;
        if(chosenSlope != null)
            return chosenSlope;
        return null;
    }
}
