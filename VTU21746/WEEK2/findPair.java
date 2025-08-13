package WEEK2;
import java.util.*;
public class findPair {
    public static void printPairs(int[] arr,int target){
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("i : "+i+" j : "+j);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Array Size : ");
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        System.out.print("Enter the Target : ");
        int target = input.nextInt();
        input.close();
        printPairs(arr,target);
    }
}
