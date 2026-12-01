package application;

import java.util.Scanner;

import entities.Champion;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Champion championA = readChampion(sc, "primeiro");
		System.out.println();

		Champion championB = readChampion(sc, "segundo");
		System.out.println();

		executeTurns(sc, championA, championB);

		sc.close();
	}

	public static Champion readChampion(Scanner sc, String label) {
		System.out.println("Digite os dados do " + label + " campeão:");
		String name = readName(sc);
		int initialLife = readNonNegative(sc, "Vida inicial: ");
		int attack = readNonNegative(sc, "Ataque: ");
		int armor = readNonNegative(sc, "Armadura: ");

		return new Champion(name, initialLife, attack, armor);
	}

	public static String readName(Scanner sc) {
		System.out.print("Nome: ");
		String name = sc.nextLine().trim();

		while (name.isBlank()) {
			System.out.println("O nome do campeão não pode ser vazio. Digite o nome do campeão: ");
			name = sc.nextLine().trim();
		}

		return name;
	}

	public static int readNonNegative(Scanner sc, String label) {
		System.out.print(label);
		int value = sc.nextInt();
		sc.nextLine();

		while (value < 0) {
			System.out.println("Erro: valor inválido! Digite um valor maior ou igual a zero: ");
			value = sc.nextInt();
			sc.nextLine();
		}

		return value;
	}

	public static void executeTurns(Scanner sc, Champion championA, Champion championB) {
		int turnCount = readNonNegative(sc, "Quantos turnos você deseja executar? ");

		System.out.println();

		for (int i = 1; i <= turnCount; i++) {
			combat(championA, championB);
			displayResult(i, championA, championB);

			if (championA.getLife() == 0 || championB.getLife() == 0) {
				break;
			}
		}

		System.out.println("FIM DO COMBATE");
	}

	public static void combat(Champion championA, Champion championB) {
		championA.takeDamage(championB);
		championB.takeDamage(championA);
	}

	public static void displayResult(int turn, Champion championA, Champion championB) {
		System.out.println("Resultado do turno " + turn + ":");
		System.out.println(championA.status());
		System.out.println(championB.status());
		System.out.println();
	}

}
