package com.java.dsa.collections;
import java.security.KeyStore.Entry;
import java.util.*;
import java.util.HashMap;

public class Hashhmap {
 public static void main(String[] args) {
    HashMap<Integer,String> hm= new HashMap<>();
    hm.put(1, "Srinath");
    hm.put(2, "Ashraf");
    hm.put(3, "Satish");
    hm.put(5, "Ajay");
    System.out.println(hm.containsKey(3));
    System.out.println(hm.get(3));
    System.out.println(hm.getOrDefault(5, "Not found"));
    
    System.out.println(hm);
   //  Set<Entry<Integer, String>> result = hm.entrySet();
   (){
      System.out.println("Lambda");
   }
    
 }
    
}
