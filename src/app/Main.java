package app;

import java.util.Scanner;
import repository.ContaRepository;
import database.CriarTabela;
import exception.ContaInvalidaException;
import exception.SaldoInsuficienteException;
import exception.ValorInvalidoException;
import model.ContaBancaria;

public class Main {

    public static void main(String[] args) {
    	CriarTabela.criarTabelaContas();
    	ContaRepository repository = new ContaRepository();
   

        Scanner scanner = new Scanner(System.in);
        ContaBancaria conta = null;
        int opcao = 0;

        System.out.println("=================================");
        System.out.println("     SISTEMA BANCÁRIO JAVA");
        System.out.println("=================================");

        do {
            try {
                System.out.println("\n========= MENU =========");
                System.out.println("1 - Criar conta");
                System.out.println("2 - Realizar depósito");
                System.out.println("3 - Realizar saque");
                System.out.println("4 - Consultar saldo");
                System.out.println("5 - Encerrar aplicação");
                System.out.println("6 - Listar contas cadastradas");
                System.out.print("Escolha uma opção: ");

                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.println("\n--- Criar Conta Bancária ---");

                        System.out.print("Nome do titular: ");
                        String titular = scanner.nextLine();

                        System.out.print("Número da conta: ");
                        String numeroConta = scanner.nextLine();

                        System.out.print("Saldo inicial: ");
                        double saldoInicial = Double.parseDouble(scanner.nextLine());

                        conta = new ContaBancaria(titular, numeroConta, saldoInicial);
		
					repository.salvar(conta);
                        
                        
                        
                        System.out.println("Conta criada e salva no banco H2 com sucesso!");
                        break;

                    case 2:
                        verificarContaCriada(conta);

                        System.out.print("Valor do depósito: ");
                        double valorDeposito = Double.parseDouble(scanner.nextLine());

                        conta.depositar(valorDeposito);
                        break;

                    case 3:
                        verificarContaCriada(conta);

                        System.out.print("Valor do saque: ");
                        double valorSaque = Double.parseDouble(scanner.nextLine());

                        conta.sacar(valorSaque);
                        break;

                    case 4:
                        verificarContaCriada(conta);

                        conta.consultarSaldo();
                        break;

                    case 5:
                        System.out.println("Aplicação encerrada. Obrigado por usar o sistema!");
                        break;
                    case 6:
                    	repository.listarContas();
                    	break;

                    default:
                        System.out.println("\tOpção inválida. Escolha uma opção de 1 a 5.");
                        break;
                }

            } catch (ContaInvalidaException e) {
                System.out.println("\tErro na conta: " + e.getMessage());

            } catch (ValorInvalidoException e) {
                System.out.println("\tErro de valor: " + e.getMessage());

            } catch (SaldoInsuficienteException e) {
                System.out.println("\tErro de saldo: " + e.getMessage());

            } catch (NumberFormatException e) {
                System.out.println("\tErro: digite apenas números quando solicitado.");

            } catch (Exception e) {
                System.out.println("\tErro inesperado: " + e.getMessage());

            } finally {
                if (opcao != 5) {
                    System.out.println("\tOperação finalizada.");
                }
            }

        } while (opcao != 5);

        scanner.close();
    }

    public static void verificarContaCriada(ContaBancaria conta)
            throws ContaInvalidaException {

        if (conta == null) {
            throw new ContaInvalidaException(
                    "\nNenhuma conta foi criada. Crie uma conta antes de realizar operações.");
        }
    }
}