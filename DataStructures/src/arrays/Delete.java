package arrays;

public class Delete {
    public static void main(String[] args) {
        SingleDimensionalArray sd = new SingleDimensionalArray(5);
        sd.Insert(0, 10);
        sd.Insert(1, 20);
        sd.Insert(2, 30);

        sd.Delete(2);
        sd.Delete(5);

        sd.Traverse();
    }
}
