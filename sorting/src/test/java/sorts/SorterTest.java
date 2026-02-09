package sorts;

import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SorterTest {
    private final Random random = new Random();

    @Property
    void bubbleSorterShouldSort(@ForAll("randomLists") List<Integer> list) {
        Sorter sorter = new BubbleSorter();
        List<Integer> original = new ArrayList<>(list);
        List<Integer> sorted = new ArrayList<>(list);

        sorter.sort(sorted);

        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i) <= sorted.get(i + 1));
        }

        Collections.sort(original);
        assertEquals(original, sorted);
    }

    @Property
    void selectionSorterShouldSort(@ForAll("randomLists") List<Integer> list) {
        Sorter sorter = new SelectionSorter();
        List<Integer> original = new ArrayList<>(list);
        List<Integer> sorted = new ArrayList<>(list);

        sorter.sort(sorted);

        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i) <= sorted.get(i + 1));
        }

        Collections.sort(original);
        assertEquals(original, sorted);
    }

    @Property
    void insertionSorterShouldSort(@ForAll("randomLists") List<Integer> list) {
        Sorter sorter = new InsertionSorter();
        List<Integer> original = new ArrayList<>(list);
        List<Integer> sorted = new ArrayList<>(list);

        sorter.sort(sorted);

        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i) <= sorted.get(i + 1));
        }

        Collections.sort(original);
        assertEquals(original, sorted);
    }

    @Property
    void heapSorterShouldSort(@ForAll("randomLists") List<Integer> list) {
        Sorter sorter = new HeapSorter();
        List<Integer> original = new ArrayList<>(list);
        List<Integer> sorted = new ArrayList<>(list);

        sorter.sort(sorted);

        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i) <= sorted.get(i + 1));
        }

        Collections.sort(original);
        assertEquals(original, sorted);
    }

    @Property
    void mergeSorterShouldSort(@ForAll("randomLists") List<Integer> list) {
        Sorter sorter = new MergeSorter();
        List<Integer> original = new ArrayList<>(list);
        List<Integer> sorted = new ArrayList<>(list);

        sorter.sort(sorted);

        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i) <= sorted.get(i + 1));
        }

        Collections.sort(original);
        assertEquals(original, sorted);
    }

    @Property
    void quickSorterShouldSort(@ForAll("randomLists") List<Integer> list) {
        Sorter sorter = new QuickSorter();
        List<Integer> original = new ArrayList<>(list);
        List<Integer> sorted = new ArrayList<>(list);

        sorter.sort(sorted);

        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i) <= sorted.get(i + 1));
        }

        Collections.sort(original);
        assertEquals(original, sorted);
    }


    // Generator for random lists
    @Provide
    Arbitrary<List<Integer>> randomLists() {
        return Arbitraries.integers()
                .between(-1000, 1000)
                .list()
                .ofSize(random.nextInt(100));       // random size from 0 to 50
    }

}