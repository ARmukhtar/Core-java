package CollectionAPI;

import java.util.*;

public class CollectionDemo1 {
    public static void main(String[] args) {
        // This can accept any type of object

//        Collection val = new ArrayList();
//
//        val.add(5);
//        val.add(5.4);
//        val. add("7");
//        val.add(6.3f);
//        val.add(new String("Hello"));
//
//        System.out.println(val);


        // This will accept only integer object

        Collection<Integer> val = new ArrayList<>();

        val.add(6);
        val.add(26);
        val.add(63);

//        System.out.println(val);
/*
         Iterator<Integer> it = val.iterator();

        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());


        while (it.hasNext()){
            System.out.println(it.next());

        }*/

        for(Object ob: val){
            System.out.println(ob);
        }

        for(Integer obj :val){
            System.out.println(obj);

        }

        List<Integer> va = new ArrayList<>();

        va.add(6);
        va.add(26);
        va.add(63);

        va.add(1, 38);

        for(int i = 0; i< val.size();i++){
            System.out.println(va.get(i));
        }

        System.out.println(va.get(2));

    }




}
