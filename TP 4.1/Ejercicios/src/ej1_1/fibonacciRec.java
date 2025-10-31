package ej1_1;

import java.util.Scanner;

public class fibonacciRec {
	public static int fibonacci(int n) {

		int res = 0;
		if (n == 1) {
			res = 1;
		}
		if (n != 1 && n != 0) {
			res = fibonacci(n - 1) + fibonacci(n - 2);
		}
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ingresar n:");
		int n = sc.nextInt();
		long ini = System.nanoTime();
		int fibonacci = fibonacci(n);
		System.out.println("El " + n + " esimo nro fibonnaci es: " + fibonacci);
		System.out.println((System.nanoTime() - ini) / 1_000_000_000.0);
	}
}