package ArrayList;
import java.lang.reflect.Array;
import java.util.*;
public class CreateArrayList {
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList(Arrays.asList(1, "abc"));
        System.out.println(arrayList);

        ArrayList<Integer> intArrayList = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
        System.out.println(intArrayList);
    }
}
