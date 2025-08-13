package WEEK1;

import java.util.Scanner;

public class uglyNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Number To find Ugly Number");
        int n = input.nextInt();
        int first = n/2;
        int second = first/3;
        int third = second/5;
        input.close();
        if (third==1){
            System.out.println("Given number"+n+" is Ugly Number");
        }
        else{
            System.out.println("Given number "+n+" is not Ugly Number");
        }
    }
}
