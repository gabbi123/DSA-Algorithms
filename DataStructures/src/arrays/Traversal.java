package arrays;

public class Traversal {
    public static void main(String[] args) {
        SingleDimensionalArray sd = new SingleDimensionalArray(5);
        sd.Insert(0, 5);
        sd.Insert(1, 20);

        sd.Traverse();
    }
}
