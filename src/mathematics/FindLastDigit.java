package mathematics;
import java.util.*;
import java.util.Scanner;

public class FindLastDigit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num:");
        int n =sc.nextInt();
        int res = Math.abs(n);
        int otp = res % 10;
        System.out.println(otp);

}
}
