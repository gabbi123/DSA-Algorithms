package ArrayList;

import java.util.ArrayList;

public class Get {
    public static void main(String[] args) {
        ArrayList<String> strArrayList = new ArrayList<String>();
        strArrayList.add("A");
        strArrayList.add("C");
        strArrayList.add(1, "B");
        System.out.println(strArrayList);

        System.out.println(strArrayList.get(2));
    }
}
