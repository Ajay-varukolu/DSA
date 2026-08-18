package basics;

import java.util.Scanner;

public class SwapNumbersUsingTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //System.out.print("enter a num:");
        int a=10;
        int b=20;
        int temp=0;
        System.out.println(" a and b is :"+a +":"+b);
        temp = a;
        a = b;
        b =temp;

        System.out.print(" a and b is :"+a +":"+b);
    }
}
