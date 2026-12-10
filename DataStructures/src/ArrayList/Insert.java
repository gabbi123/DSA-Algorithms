package ArrayList;

import java.util.ArrayList;

public class Insert {
    public static void main(String[] args) {
        ArrayList<Integer> intArrayList = new ArrayList<Integer>();

        intArrayList.add(1);
        intArrayList.add(2);
        intArrayList.add(1, 3);

        System.out.println(intArrayList);
    }
}
