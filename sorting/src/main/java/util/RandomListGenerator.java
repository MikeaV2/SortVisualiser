package util;

import java.util.Random;

public class RandomListGenerator {
    public static SwapList<Integer> create(int n){
        Random random = new Random();
        SwapList<Integer> list = new SwapList<>(n);
        SwapList<Integer> helper = new SwapList<>(n);
        for(int i=0;i<n;i++){
            helper.add(i,i);
        }
        int range=n;
        int ind;
        int val;
        for(int i=0;i<n;i++){
            ind=random.nextInt(range);
            val=helper.get(ind)+1;
            helper.swap(ind,range-1);
            range--;
            list.add(val);
        }
        return list;
    }
}
