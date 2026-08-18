package basics;

import java.util.Scanner;

public class SwapStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //System.out.print("enter a num:");
        String fruit1 ="apple";
        String fruit2 = "orange";
        System.out.println("fruit1 and fruit2:"+fruit1+":"+fruit2);

        String buffer ="";
        buffer = fruit1;
        fruit1 = fruit2;
        fruit2 = buffer;

        System.out.println("fruit1 and fruit2:"+fruit1+":"+fruit2);
    }
}
