package event;

public class EventQueue implements EventQueueInterface {
    private Event[] tab = new Event[32];
    private int size = 0;

    public void addEvent(Event newEvent) {
        if(size == tab.length) {
            tab = java.util.Arrays.copyOf(tab, tab.length * 2);
        }

        // We set a indicator on the position of newEvent
        int i = size - 1;

        while(i >= 0 && tab[i].getScheduledTime() > newEvent.getScheduledTime()) {
            tab[i + 1] = tab[i];
            i--;
        }
        tab[i + 1] = newEvent;
        size++;
    }

    public Event getFirstEvent() {
        assert !isEmpty() : "Attempt at taking an event from an empty queue";

        Event firstEvent = tab[0];
        for(int i = 0; i < size - 1; i++) {
            tab[i] = tab[i + 1];
        }
        size--;
        return firstEvent;
    }

    public boolean isEmpty() {
        if(size == 0){
            return true;
        }
        return false;
    }

}
