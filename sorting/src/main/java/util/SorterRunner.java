package util;

import sorts.Sorter;

public class SorterRunner implements Runnable {

    private final Sorter sorter;
    private final SwapList<Integer> list;

    public SorterRunner(Sorter sorter, SwapList<Integer> list){
        this.sorter=sorter;
        this.list=list;
    }

    @Override
    public void run() {
        sorter.sort(list);

    }


}
