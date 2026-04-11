package util;

import java.util.List;

public class BinarySearcher {


    public static int binarySearch(List<Integer> list, int to, int value){
        return binarySearch(list,0,to,value);
    }
    public static int binarySearch(List<Integer> list, int value){
        if (list.isEmpty()) return 0;

        if (value< list.getFirst()){
            return 0;
        }
        return binarySearch(list,list.size()-1,value);
    }

    public static int binarySearch(List<Integer> list, int left, int right, int value) {


        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (value == list.get(mid)) {
                return mid;
            } else if (list.get(mid) > value) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
