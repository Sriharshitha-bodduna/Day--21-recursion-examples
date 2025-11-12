package com.codegnan.oopexamples;

import java.util.Scanner;

public class SumArray {
	    // Recursive method to compute sum of array elements
	    public static int sumArray(int[] arr, int n) {
	        // Base case: empty array (or no elements left)
	        if (n == 0) {
	            return 0;
	        }
	        // Recursive case: sum of array = last element + sum of remaining elements
	        return arr[n - 1] + sumArray(arr, n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        int n = sc.nextInt(); // Read array size
	        
	        // Handle case for empty array
	        if (n == 0) {
	            System.out.println(0);
	            sc.close();
	            return;
	        }
	        
	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        sc.close();
	        
	        // Output the sum of array elements
	        System.out.println(sumArray(arr, n));
	    }
	}