package CollectionAPI;


import java.util.*;

public class CollectionDemo3 {

    public static void main(String[] args) {
        // Collection is a class

//        List<Integer> val = new ArrayList<>();

//        val.add(67);
//        val.add(29);
//        val.add(24);
//        val.add(26);

//        Collections.sort(val);
//        Collections.reverse(val);

//        System.out.println(val);

//        for(Integer i: val){
//            System.out.println(i);
//        }

//        Set: this does not allow Duplicate, and it gives its element randomly

        Set<Integer> set1 = new HashSet<>();

//        Set<Integer> set1 new TreeSet<>();  // This will sort by default
//
//        set1.add(23);
//        set1.add(23);
//        set1.add(35);
//        set1.add(14);
//        set1.add(38);
//
//
//        System.out.println(set1);

        // Map: this is a key value pair type.

//
//        Map<String,Integer> myMap = new HashMap<>();
//
//        myMap.put("david", 78);
//        myMap.put("alex",67);
//        myMap.put("anderson", 54);
//        myMap.put("peace", 72);

//         myMap.put("david", 89); // it does not allow duplicate key

//        System.out.println(myMap);
//        System.out.println(myMap.get("david"));
//
//        System.out.println(myMap.keySet());
//
//        String name ="Alex";
//
//        int v = name.length();
//
//
//        Set<String> keys = myMap.keySet();
//
//        for(String k: keys){
//            System.out.println(k+ " : "+ myMap.get(k));
//        }
//


        // Stack (lifo) -> last in first out


        Stack<Integer> val = new Stack<>();

        val.add(23);
        val.add(17);
        val.add(35);

        System.out.println(val);

        System.out.println(val.peek());

        val.push(48);

        System.out.println(val.peek());

        System.out.println(val);

        val.pop();

        System.out.println(val);

        System.out.println(val.peek());

//        Queue (fifo) -> first in first out

        Queue<Integer> val1 = new LinkedList<>();

        val1.add(27);
        val1.add(47);
        val1.add(33);

        System.out.println(val1);
//        val.poll();

        System.out.println(val1);

        System.out.println(val1.peek());

        System.out.println(val1);

        val1.remove();

        System.out.println(val1);

        val1.remove(47);

        System.out.println(val1);












    }
}
