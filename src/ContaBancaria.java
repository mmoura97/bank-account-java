import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nomeCliente = "Matheus Moura";
        String tipoDeConta = "Conta Corrente";
        double saldo = 10500.99;
        int opcao = 0;

        System.out.println("**************************** \n");
        System.out.println("Dados do Cliente: ");
        System.out.println("Nome: " + nomeCliente);
        System.out.println("Tipo de Conta: " + tipoDeConta);
        System.out.printf("Saldo: %,.2f%n", saldo);
        System.out.println("\n****************************");

        while (opcao != 4) {

            System.out.println("1. Consultar Saldo ");
            System.out.println("2. Depositar um Valor ");
            System.out.println("3. Transferir Valor ");
            System.out.println("4. Sair ");
            System.out.println("Digite a opcao desejada: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("O seu saldo é: %,.2f%n", saldo);
                    break;
                case 2:
                    System.out.println("Digite o valor a ser Depositado: ");
                    double deposito = input.nextDouble();
                    saldo += deposito;
                    System.out.printf("O valor que você recebeu é:   %,.2f%n", saldo);
                    break;
                case 3:
                    System.out.println("Qual o valor que deseja transferir? ");
                    double transferencia = input.nextDouble();
                    if (transferencia > saldo || transferencia < -saldo) {
                        System.out.println("Saldo insuficiente");
                    } else if (transferencia <= 0) {
                        System.out.println("Valor inválido");
                    } else {
                        saldo -= transferencia;
                        System.out.printf("A transferencia foi realizada, seu novo saldo é: %,.2f%n", saldo);
                    }
                    break;
                case 4:
                    System.out.println("Sessão finalizada.");
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        }

    }
}
