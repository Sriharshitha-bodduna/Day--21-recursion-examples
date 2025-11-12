package com.codegnan.oopexamples;

import java.util.Scanner;

public class PairSum {

	    // Recursive method to check if any adjacent pair sums to target
	    public static boolean hasPairSum(int[] arr, int n, int target) {
	        // Base case: if array has fewer than 2 elements, no pair can be formed
	        if (n < 2) {
	            return false;
	        }

	        // Check if the last two elements sum to target
	        if (arr[n - 1] + arr[n - 2] == target) {
	            return true;
	        }

	        // Recursive call: check remaining part of the array
	        return hasPairSum(arr, n - 1, target);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt(); // Array size
	        
	        // Handle case of empty array
	        if (n == 0) {
	            System.out.println("not found");
	            sc.close();
	            return;
	        }

	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int target = sc.nextInt(); // Read target value
	        sc.close();

	        // Perform recursive search
	        if (hasPairSum(arr, n, target)) {
	            System.out.println("found");
	        } else {
	            System.out.println("not found");
	        }
	    }
	}