package arrays;

public class Search {
    public static void main(String[] args) {
        SingleDimensionalArray sd = new SingleDimensionalArray(5);
        sd.Insert(0, 5);
        sd.Insert(1,25);

        sd.Search(25);
        sd.Search(50);
    }
}
