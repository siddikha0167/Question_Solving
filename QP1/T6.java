package QP1;

import java.util.Scanner;

public class T6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Total Working hours of employee in a week : ");
        int wh=sc.nextInt();
        int RWH=40;
        int RemainingWH=wh-RWH;
        int RWS=RWH*200;
        int EWS=RemainingWH*300;
        System.out.println("Employee's weekly salary :"+(RWS+EWS));
    }
}
