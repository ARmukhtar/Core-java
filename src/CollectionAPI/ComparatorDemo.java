package CollectionAPI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();

        list1.add(25);
        list1.add(35);
        list1.add(24);
        list1.add(17);
        list1.add(13);

        Comparator<Integer> c = (i,j) -> (i%10<j%10)? -1 :1;

        Collections.sort(list1,c);

        Collections.sort(list1,(i,j) -> (i%10<j%10)? -1 :1);

        System.out.println(list1);

        for (Integer i : list1){
            System.out.println(i);
        }
    }
}
