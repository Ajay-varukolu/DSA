package mathematics;

import java.util.Scanner;
// Time Complexity: O(log n)
// Space Complexity: O(1)

public class PalindromeNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num:");
        int n= sc.nextInt();
        boolean res = palindrome(n);
        System.out.println("result:"+res);

    }

     static boolean palindrome(int n) {
        int rev = 0;
        int temp=n;
        while(temp!=0){
           int ld = temp%10;
            rev= rev*10+ld;
            temp = temp/10;
        }
        return(rev==n);
    }
}
