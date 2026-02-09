package org.example;

import sorts.InsertionSorter;
import sorts.Sorter;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {


//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            IO.println("i = " + i);
//        }

        Sorter insertionSorter = new InsertionSorter();
        List<Integer> list = new ArrayList<>(List.of(2, 1, 3, 7));
        insertionSorter.sort(list);
        IO.println(list);
    }
}
