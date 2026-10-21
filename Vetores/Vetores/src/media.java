import java.util.Scanner;

public class media {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		
		final int TAM = 10;
		
		int a[], media, soma = 0, i;
		
		a = new int [TAM];
		
		for(i=0; i<TAM; i++) {
            System.out.println("Digite o "+(i+1)+" valor do vetor A");
            a[i] = ler.nextInt();
            
            soma = soma + a[i];
        }
		
		media = soma/10;
		System.out.println("A media dos valores é: " +media);
		
	}

}
