package sorts;

import util.SwapList;

public class BubbleSorter extends Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();

        for (int end = list.size() - 1; end > 0; end--) {

            boolean swapped = false;

            for (int i = 0; i < end; i++) {
                if (cmp.greater(list.get(i), list.get(i + 1))) {
                    list.swap(i, i + 1);
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

}
