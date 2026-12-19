package ArrayProblems;

public class Pairs {
    public static void main(String[] args) {
        int[] intArray = {1, 2, 3, 4};
        Pairs(intArray);
    }

    public static void Pairs(int[] intArray) {
        for (int i = 0; i < intArray.length; i++) {
            for (int j = 0; j < intArray.length; j++) {
                System.out.println("[" + intArray[i] + " " + intArray[j] + "]");
            }
        }
    }
}
