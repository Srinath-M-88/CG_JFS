package com.java.dsa.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

public class ListsBasic {
    public static void main(String[] args) {
        // ArrayList al= new ArrayList<>();
      //  LinkedList al= new LinkedList<>();
    //   Stack al= new Stack<>();
    Vector al= new Vector<>();
    System.out.println("Initial size"+al.size());
    System.out.println("Actual capacity"+al.capacity());
        al.add(34);
        al.add(44);
        al.add(null);
        al.add("soma");
        al.add("devasena");
        al.add(true);
        al.add("bahubali");
        System.out.println("final size"+al.size());
        System.out.println("final capacity"+al.capacity());
    System.out.println(al);

    }
    
}
