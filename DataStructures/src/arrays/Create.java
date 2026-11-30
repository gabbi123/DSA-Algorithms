package arrays;

import java.util.Arrays;

public class Create {
    public static void main(String[] args) {
        int[] intArrays;
        intArrays = new int[3];
        intArrays[0] = 1;
        intArrays[1] = 2;

        System.out.println(Arrays.toString(intArrays));

        //shortcut
        int[] intArrays2 = {1, 2, 3};

        System.out.println(Arrays.toString(intArrays2));
    }
}
