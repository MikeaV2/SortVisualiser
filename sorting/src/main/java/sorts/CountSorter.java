package sorts;

import util.SwapList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CountSorter extends Sorter{

    @Override
    public void sort(SwapList<Integer> list){
        resetComparisons();
        if(list.isEmpty()){
            return;
        }
        Optional<Integer> maxOptional=list.stream().max(Integer::compare);
        Optional<Integer> minOptional=list.stream().min(Integer::compare);

        int push=minOptional.get();
        int ceil=maxOptional.get()+1-push;

        List<Integer> plusList= list.stream()
                .map(i->i-push)
                .toList();

        List<Integer> countList = new ArrayList<>(Collections.nCopies(ceil, 0));
        List<Integer> sortedList = new ArrayList<>(Collections.nCopies(list.size(), 0));

        for (int i = list.size() - 1; i >= 0; i--) {
            countList.set(plusList.get(i),countList.get(plusList.get(i))+1);
        }

        for(int i = 1;i<ceil;i++){
            countList.set(i,countList.get(i)+countList.get(i-1));
        }

        for(int i=list.size()-1;i>=0;i--){
            countList.set(plusList.get(i),countList.get(plusList.get(i))-1);
            sortedList.set(countList.get(plusList.get(i)),plusList.get(i));
        }


        for(int i=0;i<list.size();i++){
            list.set(i,sortedList.get(i)+push);
        }

    }
}
