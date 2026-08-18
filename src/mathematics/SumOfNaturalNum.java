package mathematics;

import java.util.Scanner;

public class SumOfNaturalNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a limit:");
        int limit = sc.nextInt();
        int result = sumOfNaturalNumbers(limit);
        System.out.print("sum is:" + result);
    }
      static int sumOfNaturalNumbers(int n){
        int sum=0;
        for(int i=1;i<=n;i++){
            sum = sum + i;
        }
        return sum;
    }
}