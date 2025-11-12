package com.codegnan.oopexamples;

import java.util.Scanner;

public class Fibonacci {
	    // Recursive method to compute nth Fibonacci number
	    public static long fibonacci(int n) {
	        // Base cases
	        if (n == 0) {
	            return 0;
	        } else if (n == 1) {
	            return 1;
	        }
	        // Recursive case: F(n) = F(n-1) + F(n-2)
	        return fibonacci(n - 1) + fibonacci(n - 2);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();  // Input index
	        sc.close();
	        
	        // Output the nth Fibonacci number
	        System.out.println(fibonacci(n));
	    }
	}