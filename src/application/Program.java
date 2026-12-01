package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Champion;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Champion championA, championB;
		
		System.out.println("Digite os dados do primeiro campeão:");
		System.out.print("Nome: ");
		String name = sc.nextLine();
		System.out.print("Vida inicial: ");
		int initialLife = sc.nextInt();
		sc.nextLine();
		System.out.print("Ataque: ");
		int attack = sc.nextInt();
		sc.nextLine();
		System.out.print("Armadura: ");
		int armor = sc.nextInt();
		sc.nextLine();
		championA = new Champion(name, initialLife, attack, armor);
		System.out.println();
		
		System.out.println("Digite os dados do segundo campeão:");
		System.out.print("Nome: ");
		name = sc.nextLine();
		System.out.print("Vida inicial: ");
		initialLife = sc.nextInt();
		sc.nextLine();
		System.out.print("Ataque: ");
		attack = sc.nextInt();
		sc.nextLine();
		System.out.print("Armadura: ");
		armor = sc.nextInt();
		sc.nextLine();
		championB = new Champion(name, initialLife, attack, armor);
		System.out.println();
		
		System.out.print("Quantos turnos você deseja executar? ");
		int shiftCount = sc.nextInt();
		System.out.println();
		
		for (int i = 1; i <= shiftCount; i++) {
			championA.takeDamage(championB);
			championB.takeDamage(championA);
			
			System.out.println("Resultado do turno " + i + ":");
			System.out.println(championA.status()); 
			System.out.println(championB.status());
			System.out.println();
			
			if (championA.getLife() == 0 || championB.getLife() == 0) {
				break;
			}
		}
		
		System.out.println("FIM DO COMBATE");
		
		sc.close();
	}
	
	// TODO: Criar metodo para os inputs, as entradas.

}
