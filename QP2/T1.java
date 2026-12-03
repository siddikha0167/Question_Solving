package QP2;

import java.util.Scanner;

public class T1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter principal, rate, and time : ");
        int p=sc.nextInt();
        int r=sc.nextInt();
        int t=sc.nextInt();
        int SI=(p*t*r)/100;
        System.out.println("Simple Interest : "+SI);
    }
}
