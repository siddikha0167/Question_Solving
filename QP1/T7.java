package QP1;

import java.util.Scanner;

public class T7 {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        
        int temp=arr[0];
        
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[4]=temp;

        for(int i=0;i<=arr.length-1;i++){
            System.out.println(arr[i]);
        }
    }
}
