//Equipe: Pedro Thomas Hehn Beskow e Gabriel Bohrer Mattje

package fag;

import java.util.Scanner;

public class caixaEletronico {

	public static void main(String[] args) {
		double saldo = 0, depositar, sacar, limite = 0;
		int i = 0, x = 0;
		int senha = 1234, self;
		
		Scanner scan = new Scanner(System.in);
		
		while (x < 3) {
			System.out.println("Digite a senha: ");
			self = scan.nextInt();
			
			if(self == senha) {
				x = 3;
				i = 0;
			}
			else {
				x = x + 1;
				System.out.println("\nSenha Incorreta!");
				i=4;
			}
		}
		
		while (i != 4) { 
			System.out.println("\nCaixa Eletronico\n1- Consultar Saldo\n2- Depositar Dinheiro\n3- Sacar Dinheiro\n4- Sair\nEscolha opção: ");
			i = scan.nextInt();
			
			if(i == 1) {
				System.out.printf("\nSaldo Atual: $%.2f", saldo);
			}
			if(i == 2) {
				System.out.println("Escreva o Valor que deseja depositar: ");
				depositar = scan.nextDouble();
				
				if (depositar < 0) {
					System.out.println("[ERRO] Insira um valor valido"); 
					}
				else {
					saldo = depositarValor(saldo, depositar);
					System.out.printf("Deposito concluido com sucesso!\nValor do deposito: $%.2f", depositar, "\nSaldo atual: $%.2f", saldo);
				}
				
			}
			if(i == 3) {
				System.out.println("Escreva o valor do saque: ");
				sacar = scan.nextDouble();
				
				if(sacar <= 500) {
				limite = limite + sacar;
					if(limite <= 500) {
						if(sacar>saldo) {
							System.out.println("[ERRO]Saldo insuficiente!");
						}
						
						else {
							saldo = sacarValor(saldo, sacar);
							System.out.printf("Saque concluido com sucesso!\nValor do saque: $%.2f", sacar, "\nSaldo atual: $%.2f", saldo);
						}
					} else {
						System.out.println("Limite Atingido!");
					}
				} else {
					System.out.println("\nVoce não pode sacar mais que seu limite");
				}
			}
			if(i > 4 || i < 0) {
				System.out.println("Opcao invalida!");
			}
			
		}
		
		System.out.println("Finalizando Sistema..."); 
	}
	
	public static double depositarValor(double valor, double saldo) {
		
		return valor + saldo;
		
	}
	
	public static double sacarValor(double valor, double saldo) {
		return valor - saldo;
	}

}