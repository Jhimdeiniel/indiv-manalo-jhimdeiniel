package com.joysistvi.s12.discussion;

import com.joysistvi.s02.discussion.Variable;

public class VariableScope {

    String name;

    public static void main(String[] args) {

        VariableScope obj = new VariableScope();

        obj.name = "Winter";
        System.out.println(obj.name);

    }

    static void printAge(){
        float temp = 38.5f;
        VariableScope obj = new VariableScope();
        obj.name = "Fall";

    }

}
