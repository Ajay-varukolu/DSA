package mathematics;

import java.util.Scanner;

// Time Complexity: O(n)
// Space Complexity: O(n)

public class FactorialWithRecursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num:");
        int n = sc.nextInt();
        int res = factorialRecursion(n);
        System.out.println("the result:" + res);
    }

    static int factorialRecursion(int n) {
        if (n == 0) {
            return 1;
        }
        return (n * factorialRecursion(n - 1));
    }
}
