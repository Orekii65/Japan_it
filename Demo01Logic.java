package com.atstu.Logic;

public class Demo01Logic {
    public static void main(String[] args) {
        int i=10;
        int j=11;
        boolean b=(i>j)&&(i==j);
        System.out.println(b);
        boolean result01=(i>j)||(i<j);
        System.out.println(result01);
        boolean result02=(i>j)^(i==j);
        System.out.println(result02);
        boolean result03=!(i>j);
        System.out.println(result03);
    }
}
