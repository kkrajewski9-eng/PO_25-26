package event;

import resort.Skier;
import resort.SkiResort;
import resort.Edge;
import resort.Chairlift;
import resort.Slope;

import utils.Utils;

public class EventArrivalAtNode extends Event {
    private final Skier skier;
    private final int nodeId;
    private final int slopeId;

    public EventArrivalAtNode(int scheduledTime, Skier skier, int nodeId, int slopeId) {
        super(scheduledTime);
        this.skier = skier;
        this.nodeId = nodeId;
        this.slopeId = slopeId;
    }

    // When skier arrives the node we take action and choose next slope
    @Override
    public void execute(EventQueueInterface mainQueue, SkiResort resort) {

        if(skier.isTracked()) {
            System.out.println(Utils.parseTimeToString(scheduledTime) +
                    ": resort.Skier " + skier.getSkierId() +
                    " finished ride on the slope nr " +  slopeId + '.');
        }
        if(scheduledTime >= 54000) {
            return;
        }

        // Here make a choice
        Edge chosenEdge = skier.findNextMove(nodeId, resort);

        if(chosenEdge instanceof Chairlift) {
            Chairlift chosenLift = (Chairlift) chosenEdge;

            if(skier.isTracked()) {
                System.out.println(Utils.parseTimeToString(scheduledTime) +
                        ": resort.Skier " + skier.getSkierId() + " entered the queue to the lift nr "
                        + chosenLift.getEdgeNumber() + '.');
            }

            chosenLift.enterQueue(skier.getSkierId(), scheduledTime);
        }
        else if(chosenEdge instanceof Slope) {
            Slope chosenSlope = (Slope) chosenEdge;

            if(skier.isTracked()) {
                System.out.println(Utils.parseTimeToString(scheduledTime) +
                        ": resort.Skier " + skier.getSkierId() + " started ride on the slope nr "
                        + chosenSlope.getEdgeNumber() + ".");
            }

            chosenSlope.increaseVisitors();

            int arrivalTime = this.scheduledTime + chosenSlope.getRideTime();

            Event newEvent = new EventArrivalAtNode(arrivalTime, skier,
                    chosenSlope.getEndNode(), chosenSlope.getEdgeNumber());
            mainQueue.addEvent(newEvent);
        }
    }

}
