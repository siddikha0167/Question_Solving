package QP2;

public class T5 {
    public static void main(String[] args) {
        int[] arr={1,-5,0,6,-6,0,8};
        int pcount=0;
        int ncount=0;
        int count=0;
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]>0){
                pcount++;
            }else if(arr[i]<0){
                ncount++;
            }else{
                count++;
            }
        }
        System.out.println("Positive count :"+pcount);
        System.out.println("Negative count :"+ncount);
        System.out.println("Zero count :"+count);
    }
}
