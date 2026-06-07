package utils;

import resort.SkiResort;

public class PrintStatistics {

    private PrintStatistics() {
        throw new UnsupportedOperationException();
    }

    public static void printResortStatistics(SkiResort resort) {

        System.out.println();
        for(int i = 0; i < resort.getSlopesNumber(); i++) {
            System.out.println(
                    "resort.Slope nr " + i  + " was visited " + resort.getSlope(i).getVisitors() + " times");
        }

        System.out.println();
        for(int i = 0; i < resort.getLiftsNumber(); i++) {
            System.out.println(
                    "Lift nr " + i  + " was visited " + resort.getChairlift(i).getVisitors() + " times");
        }
    }
}
