package com.atstu.ternary;

public class Demo03Ternary {
    public static void main(String[] args) {
        int a=60;
        int b=70;
        int c=80;
        int max1=a>b?a:b;
        int max2=max1>c?max1:b;
        System.out.println("max2 = " + max2);
    }
}
