package sorts;

import util.SwapList;

public class MergeSorter extends Sorter {

    private int[] helpArray;

    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();
        helpArray = new int[list.size()];
        mergeSort(list, 0, list.size());
    }

    private void mergeSort(SwapList<Integer> list, int from, int to) {
        if (to-from>1) {
            int mid = from + (to-from)/2;
            mergeSort(list,from,mid);
            mergeSort(list,mid,to);
            merge(list, from, mid, to);
        }
    }

    private void merge(SwapList<Integer> list, int from, int mid, int to) {
        int leftInd = from;
        int rightInd = mid;
        int mainInd = from;

        while (leftInd < mid && rightInd < to) {
            Integer leftItem = list.get(leftInd);
            Integer rightItem = list.get(rightInd);
            if (cmp.greater(leftItem,rightItem)) {
                helpArray[mainInd]=rightItem;
                rightInd++;
            } else {
                helpArray[mainInd]=leftItem;
                leftInd++;
            }
            mainInd++;
        }

        while (rightInd < to) {
            helpArray[mainInd] =list.get(rightInd);
            mainInd++;
            rightInd++;
        }

        while (leftInd < mid) {
            helpArray[mainInd]= list.get(leftInd);
            mainInd++;
            leftInd++;
        }

        for(int t = from; t<to;t++){
            list.set(t,helpArray[t]);
        }
    }
}
