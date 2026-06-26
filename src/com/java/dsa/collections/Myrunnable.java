package com.java.dsa.collections;

public class Myrunnable {
    //@Override
    // public void run(){
    //     for(int i=0;i<=10;i++){
    //         System.out.println("seetha thread");
    //     }
    // }
    public static void main(String[] args) {
        Runnable r=()->{
            for(int i=0;i<=10;i++){
                System.out.println("seetha thread");
            }
        };
      //  Myrunnable mr= new Myrunnable();
        Thread t= new Thread(r);
        t.start();
        
    }
    
}
