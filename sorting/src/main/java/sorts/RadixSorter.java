package sorts;

import util.SwapList;

import java.util.*;

public class RadixSorter implements Sorter {
    @Override
    public void sort(SwapList<Integer> list) {
        if (list.isEmpty()) {
            return;
        }
        SwapList<Integer> positives = new SwapList<>();
        SwapList<Integer> negatives = new SwapList<>();
        int max = list.getFirst();
        for (int integer : list) {
            if (max < integer) {
                max = integer;
            }
            if (integer >= 0) {
                positives.add(integer);
            } else {
                negatives.add(-integer);
            }
        }

        int length = (int) Math.log10(Math.abs(max) + 1) + 1;

        TweakedCountSorter sorter = new TweakedCountSorter();
        for (int i = 0; i <= length; i++) {
            sorter.sort(positives, i);
            sorter.sort(negatives, i);
        }
        boolean assigningNegatives = true;
        for (int i = 0; i < list.size(); i++) {
            if (assigningNegatives) {
                if (i < negatives.size()) {
                    list.set(i, -negatives.get(negatives.size()-1-i));
                }
                else{
                    assigningNegatives=false;
                }
            }
            if(!assigningNegatives) {
                list.set(i, positives.get(i-negatives.size()));
            }


        }

    }

    private int numberAt(int number, int ind) {
        number = Math.abs(number);
        int tail = (int) Math.pow(10, ind);
        return (number / tail) % 10;
    }

    private class TweakedCountSorter {

        public void sort(SwapList<Integer> list, int ind) {
            Map<Integer, Integer> sortBy = new HashMap<>();
            for (Integer integer : list) {
                sortBy.put(integer, numberAt(integer, ind));
            }

            if (list.isEmpty()) {
                return;
            }
            int ceil = 10;


            List<Integer> countList = new ArrayList<>(Collections.nCopies(ceil, 0));
            List<Integer> sortedList = new ArrayList<>(Collections.nCopies(list.size(), 0));

            for (int i = list.size() - 1; i >= 0; i--) {
                countList.set(sortBy.get(list.get(i)), countList.get(sortBy.get(list.get(i))) + 1);
            }

            for (int i = 1; i < ceil; i++) {
                countList.set(i, countList.get(i) + countList.get(i - 1));
            }

            for (int i = list.size() - 1; i >= 0; i--) {
                countList.set(sortBy.get(list.get(i)), countList.get(sortBy.get(list.get(i))) - 1);
                sortedList.set(countList.get(sortBy.get(list.get(i))), list.get(i));
            }


            for (int i = 0; i < list.size(); i++) {
                list.set(i, sortedList.get(i));
            }
        }
    }

}


