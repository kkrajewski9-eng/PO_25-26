package event;

public interface EventQueueInterface {
    void addEvent(Event newEvent);

    Event getFirstEvent();

    boolean isEmpty();
}
