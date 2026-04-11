package sorts;

import util.SwapList;

import java.util.*;

public class RadixSorter extends Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();
        if (list.isEmpty()) {
            return;
        }

        int max = 0;
        for (int value : list) {
            if (value > max) {
                max = value;
            }
        }

        int length = digitCount(max);
        CountSorter sorter = new CountSorter();

        for (int i = 0; i < length; i++) {
            sorter.sort(list, i);
        }
    }

    private int digitCount(int number) {
        if (number == 0) {
            return 1;
        }
        return (int) Math.log10(number) + 1;
    }

    private int digitAt(int number, int ind) {
        int divisor = 1;
        for (int i = 0; i < ind; i++) {
            divisor *= 10;
        }
        return (number / divisor) % 10;
    }

    private class CountSorter {
        public void sort(SwapList<Integer> list, int ind) {
            if (list.size() <= 1) {
                return;
            }

            int[] count = new int[10];
            List<Integer> sortedList = new ArrayList<>(Collections.nCopies(list.size(), 0));

            for (Integer integer : list) {
                int digit = digitAt(integer, ind);
                count[digit]++;
            }

            for (int i = 1; i < 10; i++) {
                count[i] += count[i - 1];
            }

            for (int i = list.size() - 1; i >= 0; i--) {
                int value = list.get(i);
                int digit = digitAt(value, ind);
                count[digit]--;
                sortedList.set(count[digit], value);
            }

            for (int i = 0; i < list.size(); i++) {
                list.set(i, sortedList.get(i));
            }
        }
    }
}