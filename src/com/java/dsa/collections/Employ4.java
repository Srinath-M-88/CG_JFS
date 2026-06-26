package com.java.dsa.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.java.basics.controlStmts.pat2;

public class Employ4 {
    int empid;
    String empname;

    public Employ4(int empid, String empname) {

        super();
        this.empid = empid;
        this.empname = empname;
    }

    public Employ4() {

    }

    @Override
    public String toString() {
        return "Employee [empid=" + empid + "empname" + empname+"]";
    }

    public static void main(String[] args) {
        ArrayList<Employ4> al = new ArrayList<>();
        al.add(new Employ4(23, "Srinath"));
        al.add(new Employ4(24, "Tirumala"));
        al.add(new Employ4(25, "Satish"));
        al.add(new Employ4(26, "Ashraf"));
        al.add(new Employ4(27, "Dinesh"));

        System.out.println(al);
        Comparator<Employ4> c = (e1, e2) -> (e1.empid < e2.empid) ? -1 : (e1.empid > e2.empid) ? 1 : 0;
        Collections.sort(al, c);
        System.out.println(al);

    }

}
