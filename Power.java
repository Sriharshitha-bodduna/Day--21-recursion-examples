package com.codegnan.oopexamples;

import java.util.Scanner;

public class Power {

	    // Recursive method to compute x^n
	    public static long power(int x, int n) {
	        // Base case: any number to the power 0 is 1
	        if (n == 0) {
	            return 1;
	        }
	        // Recursive case: x^n = x * x^(n-1)
	        return x * power(x, n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int x = sc.nextInt();  // base
	        int n = sc.nextInt();  // exponent
	        sc.close();

	        // Output the result of x^n
	        System.out.println(power(x, n));
	    }
	}