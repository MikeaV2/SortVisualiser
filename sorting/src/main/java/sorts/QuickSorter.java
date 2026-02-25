package sorts;

import util.SwapList;

import java.util.List;
import java.util.Random;

public class QuickSorter implements Sorter {

    @Override
    public void sort(SwapList<Integer> list) {
        quickSort(list, 0, list.size() - 1);
    }

    private void quickSort(SwapList<Integer> list, int bgn, int end) {
        if (bgn < end) {
            int pivot = partition(list, bgn, end);
            quickSort(list, bgn, pivot - 1);
            quickSort(list, pivot + 1, end);
        }
    }

    private int partition(SwapList<Integer> list, int bgn, int end) {
        Random random = new Random();
        int randomInd = random.nextInt(bgn, end + 1);
        list.swap(end,randomInd);
        int value = list.get(end);
        int ind = bgn - 1;
        for (int j = bgn; j < end; j++) {
            if (list.get(j) <= value) {
                ind++;
                list.swap(ind,j);
            }
        }
        list.swap(end,ind+1);
        return ind + 1;
    }
}
