package sorts;

import java.util.List;

public class SelectionSorter implements Sorter {
    @Override
    public void sort(List<Integer> list) {
        for (int j = 0; j < list.size() - 1; j++) {
            int minIndex = j;
            for (int i = j + 1; i < list.size(); i++) {
                if (list.get(minIndex) > list.get(i)) {
                    minIndex = i;
                }
            }
            if (minIndex != j) {
                Integer temp = list.get(j);
                list.set(j, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}
