package ej2_1_i;

import java.util.Random;

public class Ejercicio_2_1_i {

	public static void main(String[] args) {

		int filas = 5;
		int[][] triangulo = new int[filas][];

		Random rand = new Random();

		// generar el triangulo de numeros
		for (int i = 0; i < filas; i++) {
			triangulo[i] = new int[i + 1];
			for (int j = 0; j <= i; j++) {
				triangulo[i][j] = rand.nextInt(100);
			}
		}

		// imprimir por pantalla el triangulo de numeros
		for (int i = 0; i < filas; i++) {
			int numElementos = triangulo[i].length;
			for (int j = 0; j < numElementos; j++) {
				System.out.printf("%2d ", triangulo[i][j]);
			}
			System.out.println();
		}
		

		int sum_max = max_path_sum(triangulo);
		System.out.println(sum_max);

	}

	public static int max_path_sum(int[][] trianguloNros) {
		int sum_max = 0;

		if (trianguloNros != null && esTrianguloRegular(trianguloNros)) {
			sum_max = max_path_sum_aux(trianguloNros, 0, 0);
		}
		return sum_max;
	}

	private static int max_path_sum_aux(int[][] trianguloNros, int i, int j) {
		int sum_max = 0;

		if (i == trianguloNros.length - 1) {
			sum_max = trianguloNros[i][j];
		} else {
			int sum_izquierda = max_path_sum_aux(trianguloNros, i + 1, j);
			int sum_derecha = max_path_sum_aux(trianguloNros, i + 1, j + 1);
			sum_max = trianguloNros[i][j] + Math.max(sum_izquierda, sum_derecha);
		}
		return sum_max;
	}

	private static boolean esTrianguloRegular(int[][] triangulo) {
		boolean esRegular = true;
		int i = 0;
		while (i < triangulo.length && esRegular) {
			if (triangulo[i] == null || triangulo[i].length != i + 1) {
				esRegular = false;
			}
			i++;
		}
		return esRegular;
	}

}
