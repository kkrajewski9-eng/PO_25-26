package utils;

public class Formulas {

    private Formulas() {
        throw new UnsupportedOperationException();
    }

    public static double trackDifficulty(int pt, int pn) {
        if(pt >= pn + 5) {
            return 0.0;
        }
        else if(pn + 5 > pt && pt > pn) {
            return 1.0 - ((double)(pt - pn) / 5.0);
        }
        else {
            return Math.max(0.2, 1.0 - ((double)(pn - pt)) / 7.0);
        }
    }

    public static double trackQuality(double ot, double bt, int kt) {
        return bt + (1.0 - bt) * Math.pow(ot, kt);
    }

    public static double totalAppeal(int pt, int pn, double ot, double bt,
                                     int kt, double ad, double aw) {
        return ad * trackDifficulty(pt, pn) + aw * trackQuality(ot, bt, kt);
    }
}
