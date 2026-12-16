package com.joysistvi.s18.discussion;

import java.util.LinkedList;
import java.util.List;

public class LinkedListColor {

    public static void main(String[] args) {

      LinkedList<String> colors = new LinkedList<>();

      colors.add("Yellow");
      colors.add("Blue");
      colors.add("Red");
      colors.add("Green");
      colors.add("White");
      colors.add("Pink");

      colors.addFirst("Black");
      colors.addLast("Violet");
      colors.removeFirst();
      colors.removeLast();
      String first = colors.getFirst();
      String last = colors.getLast();


        System.out.println(first);
        System.out.println(last);
    }
}
