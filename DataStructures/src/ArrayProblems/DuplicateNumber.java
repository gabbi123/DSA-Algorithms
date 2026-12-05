package ArrayProblems;

import java.util.Arrays;

//Write a function which takes integer array as a parameter
//and returns a new integer array with unique elements. (remove duplicates)
//removeDuplicates({1, 1, 2, 2, 3, 4, 5})
//Output : [1, 2, 3, 4, 5]
public class DuplicateNumber {
    public static int[] removeDuplicates(int[] arr) {
        int length = arr.length;
        int index = 0;
        int[] uniqueArray = new int[length];

        for (int i = 0; i < length; i++) {
            boolean isDuplicate = false;

            for(int j = i + 1; j < length; j++){
                if(arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if(!isDuplicate){
                uniqueArray[index] = arr[i];
                index++;
            }
        }
        return Arrays.copyOf(uniqueArray, index);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(removeDuplicates(new int[]{1, 1, 2, 2, 3, 4, 5})));
    }
}
