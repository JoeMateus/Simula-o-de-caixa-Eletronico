package simulacao.caixa;

import java.util.Scanner;

public class SimulacaodeCaixaEletronico {
    // variavel global onde todos metodos podem usar
    static double saldo = 900.00;

    public static void main(String[] args) {
        // deixa o usuario digitar no console
        Scanner sc =  new Scanner(System.in);
        int op;
        // repete ate o usuario encerrar
        // menu para o usuario escolher a opçao
        do {
            System.out.println("\n****CAIXA ELETRONICO*****");
            System.out.println("1- Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Encerrar");
            System.out.println("Escolha uma opção acima");
            // le a opção
            op = sc.nextInt();
            // as opções para o usuario e vai imprimir na tela
            switch(op) {
                case 1:
                    verSaldo();
                    break;
                case 2:
                    System.out.println("Digite o valor para depositar:");
                    double deposito =  sc.nextDouble();
                    depositar(deposito);
                    break;
                case 3:
                    System.out.print("Digite o valor para saque: ");
                    double saque = sc.nextDouble();
                    sacar(saque);
                    break;
                case 4:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            // escolhe uma opçaõ ate o usuario encerrar
        }while (op != 4);
        sc.close();
    }
    // mostra o saldo atual
    public static void verSaldo() {
        System.out.println("Saldo atual: R$" + saldo);
    }
    // adiciona saldo e tambem mostra o saldo invalido se for abaixo de 0.
    public static void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito!");
        } else {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
            verSaldo();
        }
    }
    // opção se sacar
    public static void sacar(double valor) {
        if (valor <= 0 ) {
            System.out.println("Valor de saque invalido");
        }else if( valor  > saldo) {
            System.out.println("Saldo insuficiente");
        }else {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso");
            verSaldo();
        }
    }
}
