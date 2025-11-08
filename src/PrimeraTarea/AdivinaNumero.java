package PrimeraTarea;

import java.util.Scanner;

public class AdivinaNumero {
	private int numero;
	/*
	 * public void juegoNumero() {
		int numCorrecto = 9;
		boolean escribeNumero = false;
		int numIntentos = 0;

		System.out.println("Vamos a jugar. Escribe un número " + numero);

		if (numero == numCorrecto) {
			System.out.println("¡Enhorabuena, has acertado!");
			escribeNumero = true;
			numIntentos++;
		} else if (numero != numCorrecto) {
			System.out.println("Incorrecto. Vuelve a intentarlo.");
			escribeNumero = true;
			numIntentos++;
			System.out.println(" Escribe un número " + numero);
		}
		if (numIntentos > 3) {
			System.out.println("Incorrecto. Has perdido");
		}

	}
	 */
	

	public static void main(String[] args) {

		int numCorrecto = 9;
		int numIntentos = 0;
		int numIntentosMaximo=3;

		Scanner sc = new Scanner(System.in);
		System.out.println("Vamos a jugar. Escribe un número: ");

		int numero = sc.nextInt();
		
		while(numIntentos<numIntentosMaximo+1) {
			if (numero == numCorrecto) {
				System.out.println("¡Enhorabuena, has acertado!");
				numIntentos++;
			} else {
				numIntentos++;
				
				if(numIntentos<=numIntentosMaximo) {
					System.out.println("Incorrecto. Vuelve a intentarlo: ");
					numero = sc.nextInt();
					
				} if(numIntentos>numIntentosMaximo) {
					System.out.println("Game over");
					numero = sc.nextInt();
				}
				
			}

		} sc.close();
		

			
	}
		
}
