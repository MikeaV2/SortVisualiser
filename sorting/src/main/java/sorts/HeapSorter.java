package sorts;

import util.SwapList;


public class HeapSorter extends Sorter{
    @Override
    public void sort(SwapList<Integer> list){
        resetComparisons();
        buildHeap(list);
        for(int i=list.size()-1;i>=1;i--){
            list.swap(0,i);
            heapify(list,i,0);
        }
    }

    private int left(int ind){
        return 2*ind+1;
    }

    private int right(int ind){
        return 2*ind+2;
    }

    private int parent(int ind){
        return (ind-1)/2;
    }

    private void heapify(SwapList<Integer> list, int size, int ind){
        int left=left(ind);
        int right=right(ind);
        int maxInd=ind;
        if(left<size && cmp.greater(list.get(left),list.get(maxInd))){
            maxInd=left;
        }
        if(right<size && cmp.greater(list.get(right),list.get(maxInd))){
            maxInd=right;
        }
        if(maxInd!=ind){
            list.swap(ind,maxInd);
            heapify(list,size,maxInd);
        }
    }
    private void buildHeap(SwapList<Integer> list){
        for(int i=parent(list.size()-1);i>=0;i--){
            heapify(list, list.size(), i);
        }
    }
}
