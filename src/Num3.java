//3.Write a program that inputs 5 numbers and stores them in an array, then calculates and
// prints their sum and average.

import java.util.Scanner;

public class Num3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] nums = new int[5];
        int sum = 0;

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            nums[i] = sc.nextInt();
            sum += nums[i];
        }

        double avg = sum / 5.0;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}
