package TwoDArrays;

public class Search {
    public static void main(String[] args) {
        TwoDimensionalArray tdArray = new TwoDimensionalArray(2, 2);
        tdArray.Insert(0, 0, 0);
        tdArray.Insert(0, 1, 1);
        tdArray.Insert(1, 0, 2);
        tdArray.Insert(1, 1, 3);

        tdArray.Search(2);
        tdArray.Search(5);
    }
}
