package arrays;

public class Read {
    public static void main(String[] args) {
        SingleDimensionalArray sd = new SingleDimensionalArray(3);
        sd.Insert(0, 10);
        sd.Insert(1, 20);

        System.out.println(sd.Read(0));
        System.out.println(sd.Read(1));
        System.out.println(sd.Read(5));
    }
}
