package com.exemplo;

public class SomaMatriz {

	public static void main(String[] args) {
		// Define as duas matrizes
		int[][] matrizA = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};

		int[][] matrizB = {
			{9, 8, 7},
			{6, 5, 4},
			{3, 2, 1}
		};

		// Cria uma nova matriz para armazenar o resultado
		int[][] matrizSoma = new int[3][3];

		// Realiza a soma das matrizes
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				matrizSoma[i][j] = matrizA[i][j] + matrizB[i][j];
			}
		}

		// Exibe o resultado no console
		System.out.println("Matriz A:");
		imprimirMatriz(matrizA);

		System.out.println("\nMatriz B:");
		imprimirMatriz(matrizB);

		System.out.println("\nMatriz Soma (A + B):");
		imprimirMatriz(matrizSoma);
	}

	// Método auxiliar para imprimir uma matriz
	public static void imprimirMatriz(int[][] matriz) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(matriz[i][j] + "\t");
			}
			System.out.println();
		}
	}
}
