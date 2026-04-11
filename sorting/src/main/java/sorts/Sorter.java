package sorts;

import util.ComparatorCount;
import util.SwapList;


public abstract class Sorter {
    protected final ComparatorCount cmp;

    public Sorter(){
        this.cmp = new ComparatorCount();
    }

    public abstract void sort(SwapList<Integer> list);

    public int getComparisons(){
        return cmp.getComparisons();
    }
    public void resetComparisons() {
        cmp.reset();
    }
}
