package Hashing;

import java.util.HashMap;

public class HashMapBasics {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1,2);
        map.put(3,4);
        map.put(5,697);

        System.out.println(map.get(5));

        if(map.containsKey(3)){
            System.out.println("key exists");
        }
        else{
            System.out.println("not exists");
        }
        System.out.println("jkshdfs");
        map.put(8, 1);
        map.put(8, map.get(8)+1);
        System.out.println(map.get(8));
    }
}
