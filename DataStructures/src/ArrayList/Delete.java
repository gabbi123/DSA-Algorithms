package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Delete {
    public static void main(String[] args) {
        ArrayList<String> strArrayList = new ArrayList<String>(Arrays.asList("A", "B", "C", "D", "E"));

        strArrayList.remove("D");
        System.out.println(strArrayList);
    }
}
