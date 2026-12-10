package ArrayList;
import java.util.*;

public class Traversal {
    public static void main(String[] args) {
        ArrayList<String> strArrayList = new ArrayList<String>();
        strArrayList.add("A");
        strArrayList.add("B");
        strArrayList.add("C");
        strArrayList.add("D");
        strArrayList.add("E");

        for (int index =0; index < strArrayList.size(); index++){
            System.out.println(strArrayList.get(index));
        }

        for (String str: strArrayList){
            System.out.println(str);
        }

        Iterator strIterator = strArrayList.iterator();

        while(strIterator.hasNext()){
            System.out.println(strIterator.next());
        }

    }
}
