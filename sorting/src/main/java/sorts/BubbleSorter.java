package sorts;

import java.util.List;

public class BubbleSorter implements Sorter{
    @Override
    public void sort(List<Integer> list) {
        for (int end = list.size() - 1; end > 0; end--) {
            boolean swapped = false;

            for (int i = 0; i < end; i++) {
                if (list.get(i) > list.get(i + 1)) {
                    int temp = list.get(i);
                    list.set(i, list.get(i + 1));
                    list.set(i + 1, temp);
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

}
