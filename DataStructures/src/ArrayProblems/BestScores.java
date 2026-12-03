package ArrayProblems;

import java.lang.reflect.Array;
import java.util.Arrays;

//Given an array, write a function to get first, second best scores from the array and return it in new array.
//Array may contain duplicates.
//myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0}
//firstSecond(myArray) // {90, 87}
public class BestScores {
    public static void main(String[] args) {
        int[] myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0};
        System.out.println(Arrays.toString(findTopTwoScores(myArray)));
    }

    public static int[] findTopTwoScores(int[] array){
        int firstBest = 0, secondBest = 0;

        for(int index = 0; index < array.length; index++){
            if(array[index] > firstBest) {
                secondBest = firstBest;
                firstBest = array[index];
            }
        }

        return new int[]{firstBest, secondBest};
    }
}
