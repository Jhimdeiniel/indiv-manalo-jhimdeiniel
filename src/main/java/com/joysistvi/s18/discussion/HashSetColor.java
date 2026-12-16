package com.joysistvi.s18.discussion;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetColor {
    public static void main(String[] args) {
        Set<String> colors = new HashSet<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");
        colors.add("Black");

        /*if (colors.contains("Black")){
            System.out.println("Set has color black");
        }

        colors.forEach(System.out::println);*/

        Iterator<String> color = colors.iterator();

        while (color.hasNext()){
            String currentColor = color.next();
            System.out.println(currentColor);
        }
    }
}
