package ArrayProblems;

//How to find maximum product of two integers in the array where all elements are positive.
//int[] intArray = {10,20,30,40,50};
//maxProduct(intArray) // (40,50)
public class MaxProduct {
    public static void main(String[] args) {
        int[] intArray = {10,20,60,40,10};
        System.out.println(maxProduct(intArray)); // (40,50)
    }

    public static String maxProduct(int[] intArray) {
        int maxProduct = 0;
        String maxProductStr = "";
        for (int i = 0; i < intArray.length; i++) {
            for (int j = i + 1; j < intArray.length; j++) {
                if (intArray[i] * intArray[j] > maxProduct) {
                    maxProduct = intArray[i] * intArray[j];
                    maxProductStr = "(" + intArray[i] + "," + intArray[j] + ")";
                }
            }
        }
        return maxProductStr;
    }
}
