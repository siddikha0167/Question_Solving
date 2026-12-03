package QP1;

import java.util.Scanner;

public class T3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int n=sc.nextInt();
        int last=n%10;
        int first=n;
        while (first>=10) {
            first=first/10;
        }
        System.out.println(first);
        System.out.println(last);
    }
}
