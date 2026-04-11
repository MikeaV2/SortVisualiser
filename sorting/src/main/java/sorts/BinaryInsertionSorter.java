package sorts;

import util.ComparatorCount;
import util.SwapList;

import java.util.List;

public class BinaryInsertionSorter extends Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();

        BinarySearcher bs = new BinarySearcher(cmp);
        for (int range = 1; range < list.size(); range++) {

            int indexTo = bs.binarySearch(list, range, list.get(range));

            for (int i = range; i > indexTo; i--) {
                list.swap(i, i - 1);
            }
        }




    }
    private static class BinarySearcher {

        private final ComparatorCount cmp;
        BinarySearcher(ComparatorCount cmp){
            this.cmp=cmp;
        }

        public int binarySearch(List<Integer> list, int to, int value){
            return binarySearch(list,0,to,value);
        }
        public int binarySearch(List<Integer> list, int value){
            if (list.isEmpty()) return 0;

            if (cmp.lesser(value, list.getFirst())){
                return 0;
            }
            return binarySearch(list,list.size()-1,value);
        }

        public int binarySearch(List<Integer> list, int left, int right, int value) {


            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (cmp.equal(value,list.get(mid))) {
                    return mid;
                } else if (cmp.greater(list.get(mid) , value)) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            return left;
        }
    }

}

