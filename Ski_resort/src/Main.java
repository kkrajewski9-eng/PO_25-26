import event.Event;
import event.EventLiftDeparture;
import event.EventQueue;
import event.EventQueueInterface;
import resort.SkiResort;
import utils.InputReader;
import utils.PrintStatistics;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EventQueueInterface mainQueue = new EventQueue();

        SkiResort resort = InputReader.readResortData(scanner, mainQueue);

        // Chairlifts initialization at 9.00
        int startTime = 32400;
        for (int i = 0; i < resort.getLiftsNumber(); i++) {
            mainQueue.addEvent(new EventLiftDeparture(startTime, i));
        }

        // Start of the simulation
        while(!mainQueue.isEmpty()) {
            Event curEvent = mainQueue.getFirstEvent();
            curEvent.execute(mainQueue, resort);
        }

        PrintStatistics.printResortStatistics(resort);

    }
}