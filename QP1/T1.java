package QP1;

import java.util.Scanner;

public class T1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Cost : ");
        int cost=sc.nextInt();
        System.out.println("Enter Profit percentage :");
        int profit=sc.nextInt();
        int percentage=(cost*profit)/100;
        int tsp=cost+percentage;
        System.out.println("Total selling price : "+tsp);
    }
}
