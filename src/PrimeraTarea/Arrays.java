package PrimeraTarea;

public class Arrays {
	public double getMedia(int[] array) {
		double suma = 0.0;
		for (int i = 0; i < array.length; i++) {
			suma += array[i];
		}
		return suma / array.length;
	}
	/*
	 * public int numNumRepetidos(int[] numerico) { int numVeces=0; for(int i=0;
	 * i<numerico.length; i++) { for(int n=i+1; n<numerico.length; n++) {
	 * if(numerico[i]==numerico[n]) { numVeces++; } else return 1; } } return
	 * numVeces; }
	 */

	public static void main(String[] args) {
		// int [] mio= {1,3,4,6,7};
		Arrays a = new Arrays();

		// System.out.println("La media de los datos es " + a.getMedia(mio));

		int[] numeros = { 1, 2, 3, 1, 5, 7, 2 };
		// System.out.println(a.numNumRepetidos(numeros));
		// int numVeces=0;
		
		
		for (int i = 0; i < numeros.length; i++) {
			int numVeces = 0;
			for (int n = 0; n < numeros.length; n++) {
				if (numeros[i] == numeros[n]) {
					numVeces++;
				} 
			} //yaContado=true;
			
				System.out.println("El numero de veces que se repite " + numeros[i] + " es " + numVeces);
			
		}
	}
}
