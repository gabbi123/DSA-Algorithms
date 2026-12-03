package ArrayProblems;
//Given 2D array calculate the sum of diagonal elements.
//myArray2D= {{1,2,3},{4,5,6},{7,8,9}};
//sumDiagonalElements(myArray2D) # 15

public class SumOfDiagonalElements2DArray {
    public static void main(String[] args) {
        int[][] array = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(sumDiagonalElements(array));
    }

    public static int sumDiagonalElements(int[][] array) {
        int index = 0;
        int length = array.length;
        int sum = 0;

        if(length == 1) return array[0][0];
        while(index < length) {
            sum += array[index][index];
            index++;
        }
        return sum;
    }
}
