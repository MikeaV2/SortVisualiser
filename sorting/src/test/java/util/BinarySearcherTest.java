package util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearcherTest {

    @Test
    void findsCorrectIndex() {
        //given
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 8);

        //when
        int index1 = BinarySearcher.binarySearch(list, 1);
        int index2 = BinarySearcher.binarySearch(list, 3);
        int index3 = BinarySearcher.binarySearch(list, 6);
        int index4 = BinarySearcher.binarySearch(list, 70);
        int index5 = BinarySearcher.binarySearch(list, -7);
        int index6 = BinarySearcher.binarySearch(list, 7);


        //then
        assertEquals(0, index1);
        assertEquals(2, index2);
        assertEquals(5, index3);
        assertEquals(7, index4);
        assertEquals(0, index5);
        assertEquals(6, index6);
    }

}