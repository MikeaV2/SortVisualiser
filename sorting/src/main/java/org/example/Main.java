package org.example;

import sorts.InsertionSorter;
import sorts.MergeSorter;
import sorts.Sorter;
import util.SwapList;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {


//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            IO.println("i = " + i);
//        }

        Sorter sorter = new MergeSorter();
        SwapList<Integer> list = new SwapList<>(List.of(2, 1, 3, 7, 4, 8, 5, 6, 9));
        list.addObserver(()->{
            IO.println(list);

        });
        sorter.sort(list);

    }
}
