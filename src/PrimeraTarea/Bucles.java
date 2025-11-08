package PrimeraTarea;

public class Bucles {
	public int resultado;
	
	public int getFactorial(int num) {
		for(int i=0; i<num; i++) {
			resultado= num*(num-i);
		} return resultado;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * *Bucles b= new Bucles();
		 */
		
		Bucles b= new Bucles();
		System.out.println(b.getFactorial(5));
		
	}

}
