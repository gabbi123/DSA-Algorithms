package ArrayProblems;
//Write a program to to check if an array contains a number in Java.
//int[] intArray = {1,2,3,4,5,6};
//searchInArray(intArray, 6); // 5
public class FindNumber {
    public static void main(String[] args) {
        int[] intArray = {1,2,3,4,5,6};
        searchInArray(intArray, 60);
    }

    public static int searchInArray(int[] intArray, int valueToSearch) {
        for (int index = 0; index < intArray.length; index++) {
            if(intArray[index] == valueToSearch) {
                System.out.println("element found at index: " + index);
                return index;
            }
        }
        System.out.println("Element not found");
        return -1;
    }
}
