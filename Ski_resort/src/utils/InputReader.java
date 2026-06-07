package utils;

import event.EventQueueInterface;
import event.EventStartOfTheDay;
import resort.*;

import java.util.Scanner;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;

public class InputReader {

    private InputReader() {
        throw new UnsupportedOperationException();
    }
    private static String getNextNonEmptyLine(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (!line.trim().isEmpty()) {
                return line;
            }
        }
        return "";
    }

    public static SkiResort readResortData(Scanner scanner, EventQueueInterface mainQueue) {

        // 1. Nodes
        String nodeLine = getNextNonEmptyLine(scanner);
        Scanner lineScanner = new Scanner(nodeLine);
        int nodesNumber = lineScanner.nextInt();
        Node[] nodes = new Node[nodesNumber];

        for (int i = 0; i < nodesNumber; i++) {
            String line = scanner.nextLine();
            lineScanner = new Scanner(line);
            lineScanner.useLocale(Locale.ENGLISH);

            int altitude = lineScanner.nextInt();
            int x = lineScanner.nextInt();
            int y = lineScanner.nextInt();

            // Possible 's' letter
            boolean isBasecamp = false;
            if (lineScanner.hasNext()) {
                String token = lineScanner.next();
                if (token.equalsIgnoreCase("s")) {
                    isBasecamp = true;
                }
            }
            nodes[i] = new Node(altitude, x, y, isBasecamp);
        }

        // 2. Chairlifts
        String liftLine = getNextNonEmptyLine(scanner);
        lineScanner = new Scanner(liftLine);
        int liftsNumber = lineScanner.nextInt();
        Chairlift[] lifts = new Chairlift[liftsNumber];

        for (int i = 0; i < liftsNumber; i++) {
            String line = scanner.nextLine();
            lineScanner = new Scanner(line);
            lineScanner.useLocale(Locale.ENGLISH);

            int startNode = lineScanner.nextInt();
            int endNode = lineScanner.nextInt();
            int lapDuration = lineScanner.nextInt();
            int chairSize = lineScanner.nextInt();
            int rideTime = lineScanner.nextInt();

            lifts[i] = new Chairlift(i, startNode, endNode, rideTime, chairSize, lapDuration);
            nodes[startNode].addLift(lifts[i]);
        }

        // 3. Slopes
        String slopeLine = getNextNonEmptyLine(scanner);
        lineScanner = new Scanner(slopeLine);
        int slopesNumber = lineScanner.nextInt();
        Slope[] slopes = new Slope[slopesNumber];

        for (int i = 0; i < slopesNumber; i++) {
            String line = scanner.nextLine();
            lineScanner = new Scanner(line);
            lineScanner.useLocale(Locale.ENGLISH);

            int startNode = lineScanner.nextInt();
            int endNode = lineScanner.nextInt();
            int difficulty = lineScanner.nextInt();
            int rideTime = lineScanner.nextInt();
            double slopeAppeal = lineScanner.nextDouble();
            double resistance = lineScanner.nextDouble();

            slopes[i] = new Slope(i, startNode, endNode, rideTime, difficulty, slopeAppeal, resistance);
            nodes[startNode].addSlope(slopes[i]);
        }

        // 4. Skiers
        Skier[] skiersArray = new Skier[16];
        int skierIdCounter = 0;

        String groupLine = getNextNonEmptyLine(scanner);
        lineScanner = new Scanner(groupLine);
        int groupsNumber = lineScanner.nextInt();

        for (int g = 0; g < groupsNumber; g++) {
            // Line 1 of 3, Number of skiers, skillLevel, spontanity and optionally tracking
            String line = scanner.nextLine();
            lineScanner = new Scanner(line);
            lineScanner.useLocale(Locale.ENGLISH);

            int skiersInGroup = lineScanner.nextInt();
            int skillLevel = lineScanner.nextInt();
            double spontaneity = lineScanner.nextDouble();

            boolean isTracked = false;
            if (lineScanner.hasNext()) {
                if (lineScanner.next().equalsIgnoreCase("s")) {
                    isTracked = true;
                }
            }

            // Linia 2 of 3: difficultyRatio, slopeConditionRatio
            String line2 = scanner.nextLine();
            lineScanner = new Scanner(line2);
            lineScanner.useLocale(Locale.ENGLISH);

            double difficultyRatio = lineScanner.nextDouble();
            double slopeConditionRatio = lineScanner.nextDouble();

            // Linia 3 of 3: startNode, startTime, interval between next skiers
            String line3 = scanner.nextLine();
            lineScanner = new Scanner(line3);
            lineScanner.useLocale(Locale.ENGLISH);

            int startNodeId = lineScanner.nextInt();
            String startTimeStr = lineScanner.next();

            int interval = 0;
            if (skiersInGroup > 1 && lineScanner.hasNextInt()) {
                interval = lineScanner.nextInt();
            }

            int groupStartTime = Utils.parseTimeToSeconds(startTimeStr);

            // Tworzenie pojedynczych narciarzy z uwzględnieniem przesunięcia w czasie
            for (int k = 0; k < skiersInGroup; k++) {
                int individualStartTime = groupStartTime + (k * interval);

                if (skierIdCounter == skiersArray.length) {
                    skiersArray = java.util.Arrays.copyOf(skiersArray, skiersArray.length * 2);
                }

                Skier skier = new Skier(
                        skierIdCounter, startNodeId, skillLevel,
                        difficultyRatio, slopeConditionRatio, spontaneity, isTracked
                );
                skiersArray[skierIdCounter] = skier;

                mainQueue.addEvent(new EventStartOfTheDay(individualStartTime, skier, startNodeId));
                skierIdCounter++;
            }
        }

        skiersArray = java.util.Arrays.copyOf(skiersArray, skierIdCounter);
        return new SkiResort(nodes, slopes, lifts, skiersArray);
    }
}