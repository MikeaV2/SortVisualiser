package sorts;

import java.util.List;
import java.util.Random;

public class QuickSorter implements Sorter {

    @Override
    public void sort(List<Integer> list) {
        quickSort(list, 0, list.size() - 1);
    }

    private void quickSort(List<Integer> list, int bgn, int end) {
        if (bgn < end) {
            int pivot = partition(list, bgn, end);
            quickSort(list, bgn, pivot - 1);
            quickSort(list, pivot + 1, end);
        }
    }

    private int partition(List<Integer> list, int bgn, int end) {
        Random random = new Random();
        int randomInd = random.nextInt(bgn, end + 1);
        Integer temp = list.get(end);
        list.set(end, list.get(randomInd));
        list.set(randomInd, temp);
        int value = list.get(end);
        int ind = bgn - 1;
        for (int j = bgn; j < end; j++) {
            if (list.get(j) <= value) {
                ind++;
                temp = list.get(ind);
                list.set(ind, list.get(j));
                list.set(j, temp);
            }
        }
        temp = list.get(end);
        list.set(end, list.get(ind + 1));
        list.set(ind + 1, temp);
        return ind + 1;
    }
}
