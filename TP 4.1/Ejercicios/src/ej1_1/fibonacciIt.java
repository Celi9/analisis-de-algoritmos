package ej1_1;

import java.util.Scanner;

public class fibonacciIt {
	public static int fibonacci(int n) {
		int f0 = 0, f1 = 1, res = 0;
		if (n != 0) {
			for (int i = 1; i < n; i++) {
				res = f0 + f1;
				f0 = f1;
				f1 = res;
			}
		}
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ingresar n:");
		int n = sc.nextInt();
		long ini = System.nanoTime();
		int fibonacci = fibonacci(n);
		System.out.println((System.nanoTime() - ini) / 1_000_000_000.0);
		System.out.println("El " + n + " esimo nro fibonnaci es: " + fibonacci);

	}
}
