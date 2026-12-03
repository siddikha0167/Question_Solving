package QP1;

import java.util.Scanner;

public class T5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={2,4,6,8,4,5};
        int sum=0;
        for(int i=0;i<arr.length;){
            sum+=arr[i];
            i=i+2;
        }
        System.out.println(sum);
    }
}
