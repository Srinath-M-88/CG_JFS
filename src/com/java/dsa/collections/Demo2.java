package com.java.dsa.collections;

import java.util.LinkedList;

public class Demo2 {
    public static void main(String[] args) {
        
    
    LinkedList li= new LinkedList<>();
    li.add(33);
    li.add(null);
    li.add("keerthi");
    li.add(34.54);
    li.add(true);
    System.out.println(li);
    System.out.println(li.get(3));
    System.out.println(li.getFirst());
    System.out.println(li.getLast());
    System.out.println(li.isEmpty());
    
}
}