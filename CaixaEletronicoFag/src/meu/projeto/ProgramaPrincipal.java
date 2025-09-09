package meu.projeto;
import java.util.Scanner;
public class ProgramaPrincipal {
	static double saldo = 0.0;
	static double limiteSaqueDiario = 500.00;
	static double saqueDiario = 0.0;
	static Scanner scanner = new Scanner (System.in); 
	 
	public static void main(String[] args) {
		
if(!autenticar()) {
	System.out.println("numero maximo de tentativas atingidas. encerrando...");
	return;
}
int opcao;
do {
	exibirMenu();
	opcao = lerOpcao();
	switch(opcao) {
	case 1: 
		consultarSaldo();
		break;
	case 2:
		depositar();
		break;
	case 3:
		sacar();
		break;
	case 4:
		System.out.println("obrigado por utilizar nosso caixa eletronico!");
		break;
		default:
		System.out.println("opcao invalida! tente novamente.");	
}
		
} while(opcao!=4);
scanner.close();	
	}
// métodos 
	public static boolean autenticar() {
		String senhaCorreta = "3123";
		int tentativas = 0;
		while (tentativas<3) {
			System.out.println("digite a senha:");
			String senha = scanner.nextLine();
			if (senha.contentEquals(senhaCorreta)) {
				System.out.println("senha correta, Bem vindo(a)!");
				return true;
			}
			else {
				tentativas++;
				System.out.println("senha incorreta! tentativas restantes: "+(3-tentativas));
				
			}
		}
		return false;
	}
	public static void exibirMenu() {
		System.out.println("\n=== caixa eletronico ===");
		System.out.println("1. consultar saldo");
		System.out.println("2. depositar dinheiro");
		System.out.println("3. sacar dinheiro");
		System.out.println("4. sair");
		System.out.println("escolha uma opcao (selecionar 4 para sair)");
		
	}
	public static int lerOpcao() {
		while (!scanner.hasNextInt()) {
			System.out.println("opcao invalida! digite apenas numeros.");
			scanner.next();
			
		}
		return scanner.nextInt();
	}
	public static void consultarSaldo() {
		System.out.printf("seu saldo atual é: R$%.2f%n", saldo);
	}
	public static void depositar() {
		System.out.print(" digite o valor do deposito: ");
		double deposito = scanner.nextDouble();
		if(deposito>0) {
			saldo += deposito;
			System.out.printf("Depósito realizado! Saldo atual = R$ %.2f%n", saldo);
			
		}
		else { 
			System.out.println("Valor inválido. O depósito deve ser maior que 0!");
		}
	}
	public static void sacar() {
		System.out.println("Digite o valor do saque:");
		double saque = scanner.nextDouble();
		if (saque <= 0) {
			System.out.println("Valor inválido. O saque deve ser maior que 0!");
		}
		else if (saque > saldo) {
			System.out.println("Saldo insuficiente!!");
		}
		else if(saqueDiario + saque > limiteSaqueDiario) {
			System.out.println("Limite diario de saque atingido. Você so pode sacar até R$:" + (limiteSaqueDiario - saqueDiario)+"hoje");		
		}
	else {
		saldo -= saque;
		System.out.printf("Saque realizado! Saldo atual: R$%.2f%n", saldo);
	}
}
}