package sorts;

import java.util.List;

public class HeapSorter implements Sorter{
    @Override
    public void sort(List<Integer> list){
        buildHeap(list);
        for(int i=list.size()-1;i>=1;i--){
            Integer temp=list.get(i);
            list.set(i,list.getFirst());
            list.set(0,temp);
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

    private void heapify(List<Integer> list, int size, int ind){
        int left=left(ind);
        int right=right(ind);
        int maxInd=ind;
        if(left<size && list.get(left)>list.get(maxInd)){
            maxInd=left;
        }
        if(right<size && list.get(right)>list.get(maxInd)){
            maxInd=right;
        }
        if(maxInd!=ind){
            Integer temp=list.get(ind);
            list.set(ind,list.get(maxInd));
            list.set(maxInd,temp);
            heapify(list,size,maxInd);
        }
    }
    private void buildHeap(List<Integer> list){
        for(int i=parent(list.size()-1);i>=0;i--){
            heapify(list, list.size(), i);
        }
    }
}
