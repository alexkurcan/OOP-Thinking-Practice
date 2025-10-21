/*
 * Name: Combination Calculator
 * Purpose: Calculate the number of combinations C(n, k)
 * Programmer: Alex Kurcan
 * Date: 10/21/2025
 */


import java.util.Scanner;

public class CombinationCalculator {

    // Step 1: Method to compute C(n, k)
    public static long getNumberOfCombinations(int n, int k) {
        // Formula: C(n, k) = n! / (k! * (n - k)!)
        
        long nFactorial = 1;
        for (int i = 1; i <= n; i++) {
            nFactorial = nFactorial * i;
        }

        long kFactorial = 1;
        for (int i = 1; i <= k; i++) {
            kFactorial = kFactorial * i;
        }

        long nMinusKFactorial = 1;
        for (int i = 1; i <= (n - k); i++) {
            nMinusKFactorial = nMinusKFactorial * i;
        }

        long result = nFactorial / (kFactorial * nMinusKFactorial);
        return result;
    }

    // Step 2: Tester program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();

        System.out.print("Enter k: ");
        int k = input.nextInt();

        long combination = getNumberOfCombinations(n, k);

        System.out.println("The C(n, k) is " + combination);
    }
}
