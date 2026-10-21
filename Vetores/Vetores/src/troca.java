import java.util.Scanner;

public class troca {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		final int TAM = 10;
		
		int a [], b [], i;
		
		a = new int [TAM];
		b = new int [TAM];
		
		 for( i=0; i<TAM; i++) {
			 System.out.println("Informe o " +(i+1)+ "numero do Vetor");
			 a[i] = ler.nextInt();
			 
	}
		 
		 
		 for( i=0; i<TAM; i++) {
			 b[i] = a[TAM - 1 - i];

}
		 
		 for( i=0; i<TAM; i++) {
			 System.out.println("Vetor B na ordem invertida: " + b[i]);
	
}
	}
}