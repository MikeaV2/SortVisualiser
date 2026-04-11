package sorts;

import util.SwapList;

import java.util.List;
import java.util.Random;

public class QuickSorter extends Sorter {

    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();
        quickSort(list, 0, list.size() - 1);
    }

    private void quickSort(SwapList<Integer> list, int bgn, int end) {
        if (bgn < end) {
            int pivot = partition(list, bgn, end);
            quickSort(list, bgn, pivot );
            quickSort(list, pivot + 1, end);
        }
    }

    private int partition(SwapList<Integer> list, int low, int high) {
        Random random = new Random();
        int pivotIndex = random.nextInt(low, high + 1);
        int pivot = list.get(pivotIndex);

        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
            } while (cmp.lesser(list.get(i) , pivot));

            do {
                j--;
            } while (cmp.greater(list.get(j) , pivot));

            if (i >= j) {
                return j;
            }

            list.swap(i, j);
        }
    }
}
