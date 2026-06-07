package event;

import resort.Skier;
import resort.SkiResort;
import resort.Edge;
import resort.Chairlift;
import resort.Slope;

import utils.Utils;

public class EventLiftArrival extends Event {
    private final int liftId;
    private final int[] passengers;

    public EventLiftArrival(int scheduledTime, int liftId, int[] passengers) {
        super(scheduledTime);
        this.liftId = liftId;
        this.passengers = passengers;
    }

    // Here we handle the skiers decisions after they leave the lift
    @Override
    public void execute(EventQueueInterface mainQueue, SkiResort resort) {
        Chairlift lift = resort.getChairlift(liftId);
        int endNodeId = lift.getEndNode();

        for (int skierId : passengers) {
            Skier skier = resort.getSkier(skierId);
            if (skier.isTracked()) {
                System.out.println(Utils.parseTimeToString(scheduledTime) +
                        ": resort.Skier " + skierId + " left chairlift nr " + liftId + ".");
            }

            if(scheduledTime >= 54000) {
                return;
            }
            Edge chosenEdge = skier.findNextMove(endNodeId, resort);

            if (chosenEdge instanceof Chairlift) {
                Chairlift chosenLift = (Chairlift) chosenEdge;

                if (skier.isTracked()) {
                    System.out.println(Utils.parseTimeToString(scheduledTime) +
                            ": resort.Skier " + skierId + " entered the queue to the chairlift nr "
                            + chosenLift.getEdgeNumber() + ".");
                }

                chosenLift.enterQueue(skier.getSkierId(), scheduledTime);
            }
            else if (chosenEdge instanceof Slope) {

                Slope chosenSlope = (Slope) chosenEdge;

                chosenSlope.increaseVisitors();

                if (skier.isTracked()) {
                    System.out.println(Utils.parseTimeToString(scheduledTime) +
                            ": resort.Skier " + skierId + " started ride on the slope nr "
                            + chosenSlope.getEdgeNumber() + ".");
                }

                int arrivalTime = this.scheduledTime + chosenSlope.getRideTime();

                Event newEvent = new EventArrivalAtNode(arrivalTime, skier,
                        chosenSlope.getEndNode(), chosenSlope.getEdgeNumber());

                mainQueue.addEvent(newEvent);
            }
        }
    }
}
