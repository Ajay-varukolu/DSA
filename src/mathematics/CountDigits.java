package mathematics;
import java.util.Scanner;

// Time Complexity: O(log n)
// Space Complexity: O(1)

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number:");
        int n = sc.nextInt();
        int result = countDigits(n);
        System.out.println("no of digits:"+result);
    }

    static int countDigits(int n) {
        int count = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }
}