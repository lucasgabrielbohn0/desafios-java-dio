package io.github.lucasgabrielbohn0;

import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Digite o numero Identificador: ");
        int numeroIdentificador = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Por favor, digite o número da Agência! ");
        String agencia = scanner.nextLine();

        System.out.println("insira o seu saldo: ");
        double saldo = scanner.nextDouble();

        System.out.println("Olá " + nome + ", obrigado por criar uma conta em nosso banco, sua agência é: " + agencia + ", conta: " +
                numeroIdentificador + " e seu saldo de: " + saldo + " já está disponível para saque");
    }
}