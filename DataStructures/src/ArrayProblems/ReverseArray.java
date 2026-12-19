package ArrayProblems;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] intArray = {1, 2, 3, 4, 5};
        Reverse(intArray);
    }
    public static void Reverse(int[] intArray) {
        for(int index =0; index < intArray.length / 2; index++) {
            int current = intArray[index];
            int swap = intArray[intArray.length - 1 - index];

            intArray[index] = swap;
            intArray[intArray.length - 1 - index] = current;
        }
        System.out.println(Arrays.toString(intArray));
    }
}
