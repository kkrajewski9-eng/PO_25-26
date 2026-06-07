package event;

import resort.Skier;
import resort.SkiResort;
import resort.Edge;
import resort.Chairlift;
import resort.Slope;

import utils.Utils;

public class EventStartOfTheDay extends Event{
    private final Skier skier;
    private final int nodeId;

    public EventStartOfTheDay(int scheduledTime, Skier skier, int nodeId) {
        super(scheduledTime);
        this.skier = skier;
        this.nodeId = nodeId;
    }

    @Override
    public void execute(EventQueueInterface mainQueue, SkiResort resort) {

        if(skier.isTracked()) {
            System.out.println(Utils.parseTimeToString(scheduledTime) +
                    ": resort.Skier " + skier.getSkierId() + " started a day in node nr "
                    + nodeId + '.');
        }
        if(scheduledTime >= 54000) {
            return;
        }

        // We find best slope and then take steps to get there

        Edge chosenEdge = skier.findNextMove(nodeId, resort);

        // If we have to use lift
        if(chosenEdge instanceof Chairlift) {
            Chairlift chosenLift = (Chairlift) chosenEdge;

            if(skier.isTracked()) {
                System.out.println(Utils.parseTimeToString(scheduledTime) +
                        ": resort.Skier " + skier.getSkierId() + " entered the queue to the lift nr "
                        + chosenLift.getEdgeNumber() + '.');
            }
            // Here we add a skier to the lift queue
            chosenLift.enterQueue(skier.getSkierId(), scheduledTime);
        }
        // When we go downhill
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
