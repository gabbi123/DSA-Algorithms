package ArrayProblems;
//Write Java function called findMissingNumberInArray that takes an integer array containing n-1
//unique elements from a range of 1 to n, with one missing number, and returns the missing number.
//myArray = {1,2,3,4,6}
//findMissingNumberInArray(myArray, 6) // 5
//Use the formula (n * (n + 1)) / 2 which  calculates the sum of the first n natural numbers.
public class MissingNumber {
    static int findMissingNumberInArray(int[] arr) {
        int actualSum = 0;
        int n = arr.length + 1;

        int expectedSum = (n * (n + 1))/2;
        System.out.println("Expected sum : " + expectedSum);
        for(int num : arr){
            actualSum += num;
        }

        System.out.println("Actual sum : " + actualSum);
        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 6};
        System.out.println("Missing number : " + findMissingNumberInArray(arr));
    }
}
