package mathematics;

import java.util.Scanner;

// Time Complexity: O(log n)
// Space Complexity: O(1)

public class ReverseNum {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a number:");
        int n= sc.nextInt();
        int res = reverseNum(n);
        System.out.print("the reverse number:"+res);

    }
    public static int reverseNum(int n) {
        int temp = n;
        int rev = 0;
        while (temp > 0) {
            int ld = temp % 10;
            rev = rev * 10 + ld;
            temp = temp / 10;
        }
        return rev;
    }
}
