package QP2;

import java.util.Scanner;

public class T3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        int produt=1;
        while (num>0) {
            int Digit=num%10;
            produt*=Digit;
            num/=10;
        }
        System.out.println(produt);
    }
}
