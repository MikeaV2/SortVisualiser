package sorts;

import java.util.List;

public enum Sorts {
    BUBBLE (new BubbleSorter()),
    SELECTION (new SelectionSorter()),
    INSERTION (new InsertionSorter()),
    MERGE (new MergeSorter()),
    HEAP (new HeapSorter()),
    QUICK (new QuickSorter()),
    COMB (new CombSorter()),
    BINRADIX( new RadixBinarySorter()),
    RADIX (new RadixSorter()),
    BININSERT(new BinaryInsertionSorter());

    private final Sorter sorter;

    Sorts(Sorter sorter){
        this.sorter=sorter;
    }

    public static List<Sorts> getValues(){
        return List.of(values());
    }

    public Sorter getSorter(){
        return this.sorter;
    }

    @Override
    public String toString(){
        return switch(this){
            case BUBBLE -> "Bubble sort";
            case SELECTION -> "Selection sort";
            case INSERTION -> "Insertion sort";
            case MERGE -> "Merge sort";
            case HEAP -> "Heap sort";
            case QUICK -> "Quick sort";
            case COMB -> "Comb sort";
            case BINRADIX -> "BinRadix sort";
            case RADIX -> "Radix sort";
            case BININSERT -> "Binary Insertion sort";
         };
    }
}
