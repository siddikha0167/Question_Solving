package QP2;

import java.util.Scanner;

public class T6 {
    public static void main(String[] args) {
        int[] arr={1234,5678,7654};
        Scanner sc=new Scanner(System.in);
        
        for(int i=0;i<=3;i++){
            System.out.println("Enter 4 digit pin :");
        int n=sc.nextInt();
            if(n==arr[0]||n==arr[1]||n==arr[2]){
                System.out.println("Access granted");
                return;
            }else{
                System.out.println("you have still "+(3-i)+" attempts");
            }
        }
        System.out.println("Account tempororly blocked!!");
    }
}
