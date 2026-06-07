package utils;

public class Utils {
    private Utils() {
        assert false : "Utility class";
    }

    private static final java.util.Random GENERATOR = new java.util.Random();

    public static boolean isSpontaneus(double epsilon) {
        return GENERATOR.nextDouble() < epsilon;
    }

    public static int getRandomChoice(int slopesNumber) {
        return GENERATOR.nextInt(slopesNumber);
    }

    public static int parseTimeToSeconds(String time) {
        String[] elements = time.split(":");
        int h = Integer.parseInt(elements[0]);
        int m = Integer.parseInt(elements[1]);
        int s = Integer.parseInt(elements[2]);

        return h * 3600 + m * 60 + s;
    }

    public static String parseTimeToString(int totalTime) {
        int h = totalTime / 3600;
        int m = (totalTime % 3600) / 60;
        int s = totalTime % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }


}
