package sorts;

import util.SwapList;


public class SelectionSorter extends Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();
        for (int j = 0; j < list.size() - 1; j++) {
            int minIndex = j;
            for (int i = j + 1; i < list.size(); i++) {
                if (cmp.greater(list.get(minIndex) , list.get(i))) {
                    minIndex = i;
                }
            }
            if (minIndex != j) {
                list.swap(j, minIndex);
            }
        }
    }
}
