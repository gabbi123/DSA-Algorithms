package TwoDArrays;

import java.util.Arrays;

public class Delete {
    public static void main(String[] args) {
        TwoDimensionalArray tdArray = new TwoDimensionalArray(2, 2);
        tdArray.Insert(0, 0, 0);
        tdArray.Insert(0, 1, 1);
        tdArray.Insert(1, 0, 2);
        tdArray.Insert(1, 1, 3);

        System.out.println(Arrays.deepToString(tdArray.twoDimensionalArray));

        tdArray.Delete(0, 1);
        tdArray.Delete(3, 3);
    }
}
