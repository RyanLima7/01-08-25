package encapsulamento;

import java.util.Scanner;

public class ContaEstruturado {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("\t== Banco Central ==");
		System.out.println("\nBom dia, seja bem-vindo(a) ao nosso Banco!");

		System.out.println("\nInforme seu nome:");
		String nome = sc.next();

		ContaBancaria cb = new ContaBancaria(100.0, nome, 0, 0, 0, "");

		System.out.println("\nOlá, " + nome + "! O que você gostaria de fazer hoje?");

		int opcao = 0;

		while (opcao != 4) {
			System.out.println("\nDeseja fazer o que mais? " + nome + "por favor informe abaixo");
			System.out.println("1 - Consultar saldo");
			System.out.println("2 - Depositar");
			System.out.println("3 - Sacar");
			System.out.println("4 - Sair");

			System.out.print("Digite o número da opção: ");
			opcao = sc.nextInt();

			if (opcao == 1) {
				System.out.println("Seu saldo atual é: R$ " + cb.getConsultarSaldo());

			} else if (opcao == 2) {
				System.out.print("Digite o valor para depositar: R$ ");
				double valor = sc.nextDouble();
				double novoSaldo = cb.getConsultarSaldo() + valor;

				cb = new ContaBancaria(novoSaldo, nome, 0, valor, valor, "");
				System.out.println("Depósito realizado com sucesso!");
				System.out.println("Novo saldo: R$ " + cb.getConsultarSaldo());

			} else if (opcao == 3) {
				System.out.print("Digite o valor para sacar: R$ ");
				double valor = sc.nextDouble();

				if (valor <= cb.getConsultarSaldo()) {
					double novoSaldo = cb.getConsultarSaldo() - valor;
					cb = new ContaBancaria(novoSaldo, nome, valor, 0, valor, "");
					System.out.println("Saque realizado com sucesso!");
					System.out.println("Novo saldo: R$ " + cb.getConsultarSaldo());
				} else {
					System.out.println("Saldo insuficiente!");
				}
			} else if (opcao == 4) {
				System.out.println("Obrigado por usar nosso banco. Até logo!");
			} else {
				System.out.println("Opção inválida! Tente novamente.");
			}
		}

		sc.close();
	}
}
