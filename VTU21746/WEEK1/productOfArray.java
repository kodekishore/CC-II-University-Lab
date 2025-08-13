package WEEK1;

import java.util.Scanner;

public class productOfArray {
    public static int product(int[] arr){
        int n = arr.length;
        int product = 1;
        for(int i=0;i<n;i++){
            product*=arr[i];
        }
        return product;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = input.nextInt();
        int arr[] =new int[n];
        System.out.println("Enter the Array Elemets : ");
        for(int i=0;i<n;i++){
            arr[i] = input.nextInt();
        }
        input.close();
        System.out.println("The Product of Given Array is : "+product(arr));
    }
}
