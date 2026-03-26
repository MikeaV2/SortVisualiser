package sorts;

import util.BinarySearcher;
import util.SwapList;

public class BinaryInsertionSorter implements Sorter {
    @Override
    public void sort(SwapList<Integer> list) {

        for (int range = 1; range < list.size(); range++) {

            int indexTo = BinarySearcher.binarySearch(list, range, list.get(range));

            for (int i = range; i > indexTo; i--) {
                list.swap(i, i - 1);
            }
        }
    }


}