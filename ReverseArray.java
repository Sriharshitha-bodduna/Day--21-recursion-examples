package com.codegnan.oopexamples;

import java.util.Scanner;

public class ReverseArray {

	    // Recursive method to reverse the array
	    public static void reverseArray(int[] arr, int start, int end) {
	        // Base case: if start >= end, stop recursion
	        if (start >= end) {
	            return;
	        }

	        // Swap elements at start and end positions
	        int temp = arr[start];
	        arr[start] = arr[end];
	        arr[end] = temp;

	        // Recursive call to move inward
	        reverseArray(arr, start + 1, end - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt(); // Read array size
	        
	        // Handle case for empty array
	        if (n == 0) {
	            System.out.println();
	            sc.close();
	            return;
	        }

	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        sc.close();

	        // Reverse the array using recursion
	        reverseArray(arr, 0, n - 1);

	        // Print the reversed array
	        for (int i = 0; i < n; i++) {
	            System.out.print(arr[i]);
	            if (i < n - 1) {
	                System.out.print(" ");
	            }
	        }
	    }
	}