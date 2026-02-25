package sorts;

import util.SwapList;

import java.util.ArrayList;
import java.util.List;

public class MergeSorter implements Sorter {

    @Override
    public void sort(SwapList<Integer> list) {
        mergeSort(list);
    }

    private void mergeSort(SwapList<Integer> list) {
        if (list.size() > 1) {
            int mid = list.size() / 2;
            SwapList<Integer> left = new SwapList<>(list.subList(0, mid));
            SwapList<Integer> right = new SwapList<>(list.subList(mid, list.size()));
            mergeSort(left);
            mergeSort(right);
            merge(list, left, right);
        }
    }

    private void merge(SwapList<Integer> list, SwapList<Integer> left, SwapList<Integer> right) {
        int leftInd = 0;
        int rightInd = 0;
        int mainInd = 0;

        while (leftInd < left.size() && rightInd < right.size()) {
            Integer leftItem = left.get(leftInd);
            Integer rightItem = right.get(rightInd);
            if (leftItem > rightItem) {
                list.set(mainInd, rightItem);
                mainInd++;
                rightInd++;
            } else {
                list.set(mainInd, leftItem);
                mainInd++;
                leftInd++;
            }
        }

        while (rightInd < right.size()) {
            list.set(mainInd, right.get(rightInd));
            mainInd++;
            rightInd++;
        }

        while (leftInd < left.size()) {
            list.set(mainInd, left.get(leftInd));
            mainInd++;
            leftInd++;
        }
    }
}
