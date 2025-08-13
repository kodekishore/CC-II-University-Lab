package WEEK2;
import java.util.*;
public class removeDuplicates {
    public static int remove(int[] arr){
        int i = 0;
        for(int j=1;j<arr.length;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        for(int j = i+1;j<arr.length;j++){
            arr[j]=0;
        }
        return i+1;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Array Size : ");
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        input.close();
        int ans = remove(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nLength of array after removing duplicates : "+ans);
    }
}
