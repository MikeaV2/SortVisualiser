package util;

public class ComparatorCount {
    private int comparisons;

    public ComparatorCount() {
        this.comparisons = 0;
    }

    public int getComparisons(){
        return this.comparisons;
    }

    public boolean greater(int a, int b) {
        comparisons++;
        return a > b;
    }

    public boolean lesser(int a, int b) {
        comparisons++;
        return a < b;
    }

    public boolean greaterOrEqual(int a, int b) {
        comparisons++;
        return a >= b;
    }

    public boolean lesserOrEqual(int a, int b) {
        comparisons++;
        return a <= b;
    }

    public boolean equal(int a, int b) {
        comparisons++;
        return a == b;
    }

    public void reset() {
        comparisons=0;
    }
}
