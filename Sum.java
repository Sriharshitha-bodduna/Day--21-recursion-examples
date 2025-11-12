package com.codegnan.oopexamples;

import java.util.Scanner;

public class Sum {
	    // Recursive method to compute the sum of first n natural numbers
	    public static int sum(int n) {
	        // Base case: when n is 0, sum is 0
	        if (n == 0) {
	            return 0;
	        }
	        // Recursive case: sum(n) = n + sum(n - 1)
	        return n + sum(n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();  // Read input number
	        sc.close();

	        // Output the sum of first n natural numbers
	        System.out.println(sum(n));
	    }
	}