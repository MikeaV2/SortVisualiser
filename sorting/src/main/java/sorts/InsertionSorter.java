package sorts;

import java.util.List;

public class InsertionSorter implements Sorter{
    @Override
    public void sort(List<Integer> list){
        for(int range=1;range<list.size();range++){
            for(int i=range; i>=1 && list.get(i-1)>list.get(i);i--){
                    Integer temp = list.get(i);
                    list.set(i, list.get(i-1));
                    list.set(i-1, temp);
            }
        }
    }
}
