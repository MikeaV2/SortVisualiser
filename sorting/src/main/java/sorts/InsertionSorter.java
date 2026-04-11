package sorts;

import util.SwapList;

public class InsertionSorter implements Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        for (int range = 1; range < list.size(); range++) {
            for (int i = range; i >= 1 && cmp.greater(list.get(i - 1) , list.get(i)); i--) {
                list.swap(i, i - 1);
            }
        }
    }
}
