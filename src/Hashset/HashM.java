package Hashset;

import java.util.HashMap;
import java.util.Map;

public class HashM {
    public static void main(String[] args) {
        HashMap<String, Integer> map=new HashMap<>();
        map.put("india", 120);
        map.put("Napal", 10);
        map.put("Bhutan", 60);
        map.put("China", 80);
        map.put("US", 110);

        System.out.println(map);
        if(map.containsKey("China")){
            System.out.println("true");
        }
        for(Map.Entry<String, Integer> e: map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
    }
}
