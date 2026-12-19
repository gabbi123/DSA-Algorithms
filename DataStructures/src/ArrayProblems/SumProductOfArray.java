package ArrayProblems;

public class SumProductOfArray {
    public static void main(String[] args) {
        int[] intArray = {1, 2, 3, 4};
        SumProductOfArray(intArray);
    }

    public static void SumProductOfArray(int[] intArray) {
        int sum = 0;
        int product = 1;

        for (int index = 0; index < intArray.length; index++) {
            sum += intArray[index];
            product *= intArray[index];
        }

        System.out.println("Sum of Array " + sum);
        System.out.println("Product of Array " + product);
    }
}
