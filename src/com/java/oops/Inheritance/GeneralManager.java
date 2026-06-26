package com.java.oops.Inheritance;

import java.util.*;

public class GeneralManager extends Employee1 {
    private int perks;

    public GeneralManager() {
        perks = 1000;
    }

    void calculateSalary() {// overriding method
        super.calculateSalary();
        System.out.println(perks + basicsalary);

    }

    public static void main(String[] args) {
        GeneralManager g1 = new GeneralManager();
        g1.calculateSalary();
        // Employee1 e1 = new Employee1();
        // e1.calculateSalary();
    }

}
