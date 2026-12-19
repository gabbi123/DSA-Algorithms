package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Search {
    public static void main(String[] args) {
        ArrayList<String> strArrayList = new ArrayList<String>(Arrays.asList("A", "B", "C", "D", "E"));
        Search("D", strArrayList);
        Search("G", strArrayList);

        int index = strArrayList.indexOf("G");
        System.out.println(index);
    }

    public static boolean Search(String element, ArrayList<String> strArrayList) {
        for (String letter: strArrayList){
            if(letter.equals(element)) {
                System.out.println("Element found");
                return true;
            }
        }
        System.out.println("Element not found");
        return false;
    }
}
