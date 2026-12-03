package TwoDArrays;

public class Insert {
    public static void main(String[] args) {
        TwoDimensionalArray tdArray = new TwoDimensionalArray(2,3);

        tdArray.Insert(0, 0, 5);
        tdArray.Insert(0, 1, 10);
        tdArray.Insert(0, 1, 30);
        tdArray.Insert(5, 5, 5);

        tdArray.AccessElement(0, 1);
        tdArray.AccessElement(3, 3);

        tdArray.Traverse();
    }
}
