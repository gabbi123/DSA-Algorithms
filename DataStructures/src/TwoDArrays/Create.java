package TwoDArrays;

import java.util.Arrays;

public class Create {
    public static void main(String[] args) {
        int[][] int2DArray;

        int2DArray = new int[2][2];

        int2DArray[0][0] = 0;
        int2DArray[0][1] = 1;
        int2DArray[1][0] = 2;
        int2DArray[1][1] = 3;

        System.out.println(Arrays.deepToString(int2DArray));

        // Inline declaration
        String[][] str2DArray = {{"A", "B"}, {"C", "D"}};

        System.out.println(Arrays.deepToString(str2DArray));

    }
}
