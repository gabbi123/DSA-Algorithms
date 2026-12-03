package TwoDArrays;

public class TwoDimensionalArray {
    int[][] twoDimensionalArray;

    public TwoDimensionalArray(int rows, int columns) {
        twoDimensionalArray = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                twoDimensionalArray[row][column] = Integer.MIN_VALUE;
            }
        }
    }

    public void Insert(int row, int column, int value){
        try {
            if(twoDimensionalArray[row][column] == Integer.MIN_VALUE) {
                twoDimensionalArray[row][column] = value;
                System.out.println("Element added to the array");
            }
            else {
                System.out.println("Element already available");
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of bound");
        }
    }

    public void AccessElement(int row, int col){
        System.out.println("Accessing element at index " + row + "," + col);

        try{
            int element = twoDimensionalArray[row][col];
            System.out.println("Element found with value " + element);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Index is out of bound");
        }
    }

    public void Traverse() {
        for (int row = 0; row < twoDimensionalArray.length; row++){
            for (int col = 0; col < twoDimensionalArray[0].length; col++) {
                System.out.print(twoDimensionalArray[row][col]);
            }
            System.out.println();
        }
    }

    public void Search(int value){
        for(int row = 0; row < twoDimensionalArray.length; row++){
            for(int col = 0; col < twoDimensionalArray[0].length; col++) {
                if (twoDimensionalArray[row][col] == value){
                    System.out.println("Value found at index " + row + "," + col);
                    return;
                }
            }
        }
        System.out.println("Value not found");
    }

    public void Delete(int row, int col){
        try{
            System.out.println("Element has been successfully deleted " + twoDimensionalArray[row][col]);
            twoDimensionalArray[row][col] = Integer.MIN_VALUE;
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Element not available at provided index " + row + "," + col);
        }
    }
}
