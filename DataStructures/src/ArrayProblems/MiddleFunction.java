package ArrayProblems;

import java.util.Arrays;

//Write a function called middle that takes an array and returns a new array that contains all but the first and last elements.
//
//myArray = [1, 2, 3, 4]
//middle(myArray)  # [2,3].
public class MiddleFunction {
    public static void main(String[] args) {
        int[] myArray = {1, 2, 3, 4, 5, 6};
        int[] targetArray = new int[myArray.length - 2];

        int index = 1;
        while (index < myArray.length - 1) {
            targetArray[index - 1] = myArray[index];
            index++;
        }
        System.out.println(Arrays.toString(targetArray));
    }
}
