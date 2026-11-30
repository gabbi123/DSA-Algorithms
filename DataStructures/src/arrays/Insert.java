package arrays;

public class Insert {
    public static void main(String[] args) {
        SingleDimensionalArray sd = new SingleDimensionalArray(3);

        sd.Insert(0, 10);
        sd.Insert(1, 20);
        sd.Insert(0, 20);
        sd.Insert(5, 50);
    }
}
