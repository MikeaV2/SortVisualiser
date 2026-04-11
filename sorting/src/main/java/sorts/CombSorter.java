package sorts;

import util.SwapList;

public class CombSorter extends Sorter{

    @Override
    public void sort(SwapList<Integer> list){
        resetComparisons();
        boolean swapped = true;
        int gap = list.size();
        int top;
        int j;
        while(gap>1 || swapped){
            gap= (int) Math.max(1,(int)gap/1.3);
            top=list.size()-1-gap;
            swapped=false;
            for(int i=0;i<=top;i++){
                j=i+gap;
                if(cmp.greater(list.get(i),list.get(j))){
                    list.swap(i,j);
                    swapped=true;
                }
            }
        }
    }
}
