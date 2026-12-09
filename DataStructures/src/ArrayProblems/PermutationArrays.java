package ArrayProblems;
//Your are given two integer arrays. Write a program to check if they are permutation of each other.
//int[] array1 = {1,2,3,4,5};
//int[] array2 = {5,1,2,3,4};
//permutation(array1, array2) --> true

public class PermutationArrays {
    public static void main(String[] args) {
        int[] array1 = {1,2,3,4,5};
        int[] array2 = {5,1,2,3,4};
        System.out.println(permutation(array1, array2)); // O(mn)
        System.out.println(permutationArrays(array1, array2)); // O(m) + O(n)
    }

    // O(mn)
    public static boolean permutation(int[] array1, int[] array2){
        if(array1.length != array2.length) return false;
        boolean isPermutationArrays = false;
        for (int val1: array1){
            for (int val2: array2) {
                if(val1 == val2) {
                    isPermutationArrays = true;
                    break;
                }
                else isPermutationArrays = false;
            }

        }
        return isPermutationArrays;
    }

    //  O(m)+ o(n)
    public static boolean permutationArrays(int[] array1, int[] array2){
        if(array1.length != array2.length) return false;
        int sum1 = 0, sum2 = 0, mul1 = 1, mul2 = 1;

        for(int val1: array1){
            sum1 += val1;
            mul1 *= val1;
        }

        for(int val2: array2){
            sum2 += val2;
            mul2 *= val2;
        }

        return (sum1 == sum2) && (mul1 == mul2);

    }
}
