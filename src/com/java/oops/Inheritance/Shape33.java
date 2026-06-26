package com.java.oops.Inheritance;

public class Shape33  implements Rectangle33, Square33{

    @Override
    public void areaR() {
        // TODO Auto-generated method stub
            int res= len*bre;
            System.out.println("The area of rectangle is: "+res);
    }

    @Override
    public void displayR() {
        // TODO Auto-generated method stub
        System.out.println("The len is "+len);
        System.out.println("The bre is "+bre);
    }

    @Override
    public void areaS() {
        // TODO Auto-generated method stub
        int res = side*side;
        System.out.println("The result is :"+res);
        
    }

    @Override
    public void displayS() {
        // TODO Auto-generated method stub
        System.out.println("The result of side is "+side);
        
    }
    public static void main(String[] args) {
        Shape33 s1= new Shape33();
        s1.displayR();
        s1.areaR();
        s1.displayS();
        s1.areaS();
        Rectangle33 r1= new Shape33();
        r1.displayR();
        r1.areaR();
        Square33 s= new Shape33();
        s.displayS();
        s.areaS();
        s.areaR();
        
    }
    
    
}
