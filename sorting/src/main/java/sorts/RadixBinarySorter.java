package sorts;
import util.SwapList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RadixBinarySorter extends Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        resetComparisons();
        if (list.isEmpty()) return;

        int max = 0;
        for (int x : list) {
            if (x > max) max = x;
        }

        int passes = bitLength(max);
        BinaryCountSorter sorter = new BinaryCountSorter();

        for (int bit = 0; bit < passes; bit++) {
            sorter.sortByBit(list, bit);
        }
    }

    private int bitLength(int n) {
        if (n == 0) return 1;
        return 32 - Integer.numberOfLeadingZeros(n);
    }

    private int bitAt(int number, int ind) {
        return (number >>> ind) & 1;
    }

    private class BinaryCountSorter {
        public void sortByBit(SwapList<Integer> list, int bitIndex) {
            if (list.size() <= 1) return;

            int[] count = new int[2];
            int n = list.size();

            for (int i = 0; i < n; i++) {
                int bit = bitAt(list.get(i), bitIndex);
                count[bit]++;
            }

            count[1] += count[0];

            List<Integer> out = new ArrayList<>(Collections.nCopies(n, 0));

            for (int i = n - 1; i >= 0; i--) {
                int value = list.get(i);
                int bit = bitAt(value, bitIndex);
                count[bit]--;
                out.set(count[bit], value);
            }

            for (int i = 0; i < n; i++) {
                list.set(i, out.get(i));
            }
        }
    }
}