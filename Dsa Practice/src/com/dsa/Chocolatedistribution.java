package com.dsa;
import java.util.Arrays;

public class Chocolatedistribution {
    public static int chocolateDistribution(int arr[], int m) {
        int n = arr.length;
        
        if (m == 0 || n == 0)
            return 0;
        if (m > n)
            return -1; 
        
        Arrays.sort(arr);
        
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i + m - 1 < n; i++) {
            int diff = arr[i + m - 1] - arr[i];
            if (diff < minDiff)
                minDiff = diff;
        }
        return minDiff;
    }

    public static void main(String[] args) {
        int[] chocolates = {12, 4, 7, 9, 2, 23, 25, 41, 30, 40, 28, 42, 30, 44, 48, 43, 50};
        int m = 7;

        int result = chocolateDistribution(chocolates, m);
        System.out.println("Minimum difference is " + result);
    }
}
