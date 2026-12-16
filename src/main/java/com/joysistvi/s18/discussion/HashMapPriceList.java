package com.joysistvi.s18.discussion;

import java.util.HashMap;
import java.util.Map;

public class HashMapPriceList {

    public static void main(String[] args) {
        Map<String, Double> priceList = new HashMap<>();

        priceList.put("Bread", 5.00d);
        priceList.put("Sandwitch", 25.00d);
        priceList.put("Bottled Water", 15.00d);

        System.out.println(priceList);
    }
}
