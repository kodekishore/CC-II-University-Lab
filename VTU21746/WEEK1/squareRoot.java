package WEEK1;

import java.util.Scanner;

public class squareRoot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number to find square root : ");
        int n = input.nextInt();
        input.close();
        int i = 1;
        while(i*i<=n){
            i+=1;
        }
        System.out.println("Square of given number "+n+" is : "+(i-1));
    }
}
