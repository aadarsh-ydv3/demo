package com.example.oops.colletionFram;

import java.util.LinkedHashMap;
import java.util.Map;

public class HashLinkedHasMap34 {
    public static void main(String[] args) {
        //HashMap / LinkedHasMap

        Map<Integer, String> map = new LinkedHashMap<>(); // HashMap

        Map<Integer, String> map2 = new LinkedHashMap<>(100);

        Map<Integer, String> map3 = new LinkedHashMap<>(100, 0.8f);

        Map<Integer, String> map4 = new LinkedHashMap<>(map3);
    }
}
