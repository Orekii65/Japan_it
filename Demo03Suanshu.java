package com.atstu.suanshu;

public class Demo03Suanshu {
    public static void main(String[] args) {
        int i = 10;
        int j=5;
        int result=j++;
        System.out.println(result);
        System.out.println(i);


        int x=10;
        int y=20;
        /*
        10+19=29
        29+12=41
        */
        result=x++ + --y + ++x;
        System.out.println(result);

        int c=10;
        c=c++;
        System.out.println(c);
        //此时还是原值反编译明显
    }
}
