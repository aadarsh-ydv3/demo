package com.example.oops.colletionFram;

import java.util.HashMap;
import java.util.Map;

public class map34 {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Aadarsh");
        map.put(102, "Binita");
        map.put(103, "Nilesh");

        map.size();
        map.isEmpty();

        //System.out.println(map.containsValue("Aadarsh"));
        //System.out.println(map.get(105));
        //System.out.println(map.put(103, "Sohan"));
        //System.out.println(map.get(103));

        //map.remove(103);

        //Map<Integer,String> map2 = new HashMap<>();

        //map.putAll(map2);

        //map.clear();

        //Set<Integer> set = map.keySet();
        //System.out.println(set);

        //Collection<String> c = map.values();
        //System.out.println(c);

        //Set<Map.Entry<Integer, String>> entries = map.entrySet();
        //System.out.println(entries);

        //System.out.println(map.getOrDefault(102, "Unknow"));
        //System.out.println(map.getOrDefault(105, "Unknown"));

        //System.out.println(map.putIfAbsent(103,"Absent "));

        //map.remove(101, "Aadarsh");

        //map.replace(101,"Chiranjiv");

        //map.replace(101, "Aadarsh ","Chiranjiv");

//        Set<Map.Entry<Integer,String>> entries = map.entrySet();
//
//        for(Map.Entry<Integer,String> entry:entries){
//            Integer key = entry.getKey();
//            String value = entry.getValue();
//
//            System.out.println(key + " , " + value);
//        }

//        Map<Integer,String> map2 = Map.of(101,"Aadarsh" ,102,"Binita",103,"Nilesh");
//        map2.put(103,"Nilesh");
    }
}
