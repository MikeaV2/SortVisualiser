package sorts;

import util.ComparatorCount;
import util.SwapList;


public interface Sorter {
    ComparatorCount cmp = new ComparatorCount();

    void sort(SwapList<Integer> list);

    default int getComparisons(){
        return cmp.getComparisons();
    }

}
