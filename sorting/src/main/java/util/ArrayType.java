package util;

import sorts.Sorts;

import java.util.List;

public enum ArrayType {
    RANDOM,
    REVERSE,
    NEARLY;



    public static List<ArrayType> getValues(){
        return List.of(values());
    }

    @Override
    public String toString() {
        return switch(this){
            case RANDOM -> "Randomly shuffled";
            case REVERSE -> "Descending order";
            case NEARLY -> "Nearly sorted array";
        };
    }
}
