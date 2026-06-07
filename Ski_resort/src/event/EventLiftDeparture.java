package event;

import resort.Skier;
import resort.SkiResort;
import resort.Edge;
import resort.Chairlift;
import resort.Slope;

import utils.Utils;

public class EventLiftDeparture extends Event{
    private final int liftId;

    public EventLiftDeparture(int scheduledTime, int liftId) {
        super(scheduledTime);
        this.liftId = liftId;
    }

    // This is empty chairlift that takes skiers waiting in the queue
    @Override
    public void execute(EventQueueInterface mainQueue, SkiResort resort) {
        Chairlift lift = resort.getChairlift(liftId);

        int[] passengers = lift.getChairliftPassengers();

        if(passengers.length > 0) {
            for(int skierId : passengers) {

                lift.increaseVisitors();

                Skier skier = resort.getSkier(skierId);
                if(skier.isTracked()) {
                    System.out.println(Utils.parseTimeToString(scheduledTime) +
                            ": resort.Skier " + skierId + " entered the lift nr " + liftId + ".");
                }
            }
            int arrivalTime = scheduledTime + lift.getRideTime();
            mainQueue.addEvent(new EventLiftArrival(arrivalTime, liftId, passengers));
        }
        int nextDepartureTime = scheduledTime + lift.getLapDuration();
        if(nextDepartureTime < 54000) {
            mainQueue.addEvent(new EventLiftDeparture(nextDepartureTime, liftId));
        }
    }
}
