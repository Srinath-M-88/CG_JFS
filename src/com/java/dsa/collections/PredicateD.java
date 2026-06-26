package com.java.dsa.collections;
import java.io.PrintStream;
import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredicateD {
    public static void main(String[] args) {
        Predicate<Integer> p = i -> i % 2 == 0;
        System.out.println(p.test(45));
        System.out.println(p.test(44));
        System.out.println(p.test(56));
    }

    String [] names={"Bahu","Katta","Balla","Ashraf","Srinath"};
    for(String str:names)
    {
        Predicate<String> p1 = s -> s.length() > 5;
        if (p1.test(str)) {
            System.out.println(str);
        }
    }
    // function:input, output-->perform some action produce some result
    Function<Integer, Integer> f = k -> k
            * k;
    System.out.println(f.apply(2));
    System.out.println(f.apply(4));
    System.out.println(f.apply(8));
    // String ---> integer
    Function<String,Integer> f1=st->st.length();
    System.out.println(f1.apply("bahu"));
        System.out.println(f1.apply("balla"));
        System.out.println(f1.apply("Ashraf"));
    //Stirng-->String
    Function<String,String> f2=wrd->wrd.toUpperCase();
    System.out.println(f2.apply("Gal"));
        System.out.println(f2.apply("bal"));
        System.out.println(f2.apply("cal"));
// consumer-->produce some result
Consumer<String> c= l->System.out.println(l);
c.accept("chatting");
c.accept("bowling");

// supplier-->get the objets
Supplier<Date> dt=()->





}
