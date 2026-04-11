package util;

import java.util.Random;

public class ListGenerator {

    public static SwapList<Integer> create(int n, ArrayType type){
        return switch(type){
            case RANDOM -> createRandom(n);
            case NEARLY -> createNearlySorted(n);
            case REVERSE -> createReverse(n);
        };
    }

    public static SwapList<Integer> createRandom(int n){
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

    public static SwapList<Integer> createReverse(int n){
        SwapList<Integer> list = new SwapList<>(n);
        for(int i=0;i<n;i++){
            list.add(n-i);
        }
        return list;
    }

    public static SwapList<Integer> createNearlySorted(int n){
        SwapList<Integer> list = new SwapList<>(n);
        for(int i=0;i<n;i++){
            list.add(i+1);
        }


        int numberOfSwaps=n/10;
        Random random = new Random();

        for (int i = 0; i < numberOfSwaps; i++) {
            int index1 = random.nextInt(n);
            int index2 = random.nextInt(n);

            while (index1 == index2) {
                index2 = random.nextInt(n);
            }

            list.silentSwap(index1, index2);
        }

        return list;
    }
}
