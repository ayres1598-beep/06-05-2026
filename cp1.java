package dsf;

import java.util.Random;
import java.util.Scanner;

public class cp1 {
public static void main(String[] args) {
	Scanner ler = new Scanner (System.in);
	Random one = new Random();

	int tentativa, numDing;
	
	System.out.println("informe um numero de 1 a 100...");
	numDing = ler.nextInt();
	ler.close();
	tentativa = one.nextInt(34) + 1;
	
	if (tentativa == numDing) {
		System.out.println("certa resposta!!!");
		}else { 
			System.out.println("você errou!" + tentativa);
		}
	}
}
