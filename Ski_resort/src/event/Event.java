package event;

import resort.Skier;
import resort.SkiResort;
import resort.Edge;
import resort.Chairlift;
import resort.Slope;

import utils.Utils;

public abstract class Event {
    protected final int scheduledTime;  // Time of an action

    public Event(int scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public int getScheduledTime() {
        return scheduledTime;
    }

    public abstract void execute(EventQueueInterface mainQueue, SkiResort resort);
}
