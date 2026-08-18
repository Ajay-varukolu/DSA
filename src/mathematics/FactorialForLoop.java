package mathematics;

import java.util.Scanner;
// Time Complexity: O(n)
// Space Complexity: O(1)

public class FactorialForLoop {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a num:");
        int n = sc.nextInt();
        int res = factorial(n);
        System.out.println("the result:"+res);
    }
    static int factorial(int n){
        int fact = 1;
        for(int i=2;i<=n;i++){
            fact= fact*i;
        }
        return fact;
    }
}
