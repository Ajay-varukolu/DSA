package mathematics;

//    0 - sun
//    1- mon
//    2 - tue
//    3 - wed
//    4 - thu
//    5- fri
//    6- sat

import java.util.Scanner;

public class DaysNBefore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a current day:");
        int current = sc.nextInt();
        System.out.println("enter a before days:");
        int before = sc.nextInt();
        int exactBefore = before % 7;
        int result = current - exactBefore;
        if(result>0)
          System.out.println(result);
        else
            System.out.println(result+7);
        }
    }


