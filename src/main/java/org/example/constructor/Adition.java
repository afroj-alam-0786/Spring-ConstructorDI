package org.example.constructor;

import com.sun.source.tree.ArrayAccessTree;

public class Adition {
    private int a;
    private int b;
    Adition(int a,int b){
        this.a=a;
        this.b=b;
        System.out.println("int and int ");

    }
    Adition(double a,double b){
        this.a=(int)a;
        this.b=(int)b;
        System.out.println("double and double");
    }
    Adition(String a,String b){
        this.a=Integer.parseInt(a);
        this.b=Integer.parseInt(b);
        System.out.println("String and String ");
    }
    public void doSum(){
        System.out.println(this.a+this.b);
    }
}
