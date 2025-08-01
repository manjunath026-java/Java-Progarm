package CollectionsProgram;

import java.util.*;

public class List1 {
    public static void main(String[] args) {
        ////--------------LIST-------------
//        List<Integer> list=new ArrayList<>();
//        list.add(12);
//        list.add(3);
//        list.add(90);
//        list.add(5);
//        list.add(-44);
//        Collections.sort(list);
//        for(Integer l:list){
//            System.out.print(l+" ");
//        }
/// /THIS IS SET
//        Set<String> set=new HashSet<>();
//        set.add("MANJU");
//        set.add("amaong");
//        set.add("MANJU");
//        for(String s: set){
//            System.out.println(s);
//        }

        ////-----Queue
//        Queue<String> q=new LinkedList<>();
//        q.add("A");
//        q.add("b");
//        q.add("c");
//        q.add("d");
//        while(!q.isEmpty()){
//            System.out.println(q.poll());
//            System.out.println(q.peek());
//        }
////--MAP
//        Map<Integer,String> map=new HashMap<>();
//        map.put(1,"A");
//        map.put(2,"b");
//        map.put(3,"c");
//        map.put(4,"d");
//        for(Map.Entry<Integer,String> m: map.entrySet()){
//            System.out.println(m.getKey()+"   "+m.getValue());
//        }
 //// ----Remove duplicates from a list using a set

//        List<String> list=Arrays.asList("manju","a","a","b");
//        Set<String> set=new HashSet<>(list);
//        System.out.println(set);

/// / Count frequency of each word in a senten
//        String sen="apple babana apple orange";
//        String[] words=sen.split(" ");
//        Map<String,Integer> wc=new HashMap<>();
//        for(String word: words){
//            wc.put(word, wc.getOrDefault(word,0)+1);
//
//        }
//        System.out.println(wc);


        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(20);
        pq.add(5);
        pq.add(10);

        while (!pq.isEmpty()) {
            System.out.println(pq.poll()); // Will print in ascending order
        }

    }
}
