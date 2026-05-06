package dsf;

import java.util.Random;
import java.util.Scanner;

public class dsf2 {
public static void main(String[] args) {
	Scanner ler = new Scanner (System.in);
	Random lets = new Random();
	
	int direcao, numDing;
	System.out.println(" 1 == direita ; 2 == esquerda ; 3 == frente ; 4 == tras");
System.out.println("escolha uma direcao");
	direcao = ler.nextInt();

 numDing = lets.nextInt(2) + 1;
while (direcao != numDing) {
		System.out.println("não me encontrei com o dragao, ainda bem!!! escolha novamente: ");
		direcao = ler.nextInt();
		
	}
ler.close();
System.out.println("oh não! encontrei o dragão");
}
}
