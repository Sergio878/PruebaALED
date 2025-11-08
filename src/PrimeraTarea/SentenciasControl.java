package PrimeraTarea;

import java.util.ArrayList;
import java.util.List;

public class SentenciasControl {
	public static List<Integer> listaPrimos(){
		//boolean esPrimo=true;
		List<Integer> primos=new ArrayList<Integer>();
		for(int numero=2; numero<=100; numero++) {
			boolean esPrimo=true;
			for(int i=2; i<numero/2;i++) {
				
				if(numero%i==0) {
					esPrimo=false;
					break;
				}
			}if(esPrimo) primos.add(numero); 
		}return primos;
		
	}
	
	public static List<Integer> descompFactores(int numero) {
		List<Integer> factores= new ArrayList<Integer>();
		int i=2;//Inicializamos i con el primer divisor posible: 2
		while(numero>1) {
			while(numero%i==0) {
			 numero=numero/i;
			 factores.add(i);
			}i++;//Vamos incrementando i hasta que la división deje de ser exacta
		}return factores;
	}
	
	
	
	public static void main(String[] args) {
		//System.out.println(listaPrimos());
		System.out.println(descompFactores(88));	
	}
}
