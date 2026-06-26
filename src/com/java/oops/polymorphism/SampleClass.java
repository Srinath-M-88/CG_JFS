package com.java.oops.polymorphism;

public class SampleClass {
    private int num1;
    private int num2;

    SampleClass(){
        num1 = 100;
        num2= 200;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + num1;
        result = prime * result + num2;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        SampleClass other = (SampleClass) obj;
        if (num1 != other.num1)
            return false;
        if (num2 != other.num2)
            return false;
        return true;
    }
    void display(){
        System.out.println(num1);
        System.out.println(num2);
    }
    @Override
    public String toString() {
        return "SampleClass [num1=" + num1 + ", num2=" + num2 + "]";
    }
    
}
