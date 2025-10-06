import java.util.*;

public class Deposito {
    public void depositar(Conta conta, Scanner sc) {
        System.out.println("Olá, " + conta.getName() + 
        "\n! Seu saldo atual é: R$" + conta.getSaldo());
        System.out.println("Digite o valor que deseja depositar: ");
        double valorDeposito = sc.nextDouble();

        if (valorDeposito <= 0) {
            System.out.println("Valor de depósito inválido. Tente novamente.");
        } else {
            double novoSaldo = conta.getSaldo() + valorDeposito;
            conta.setSaldo(novoSaldo);
            System.out.println("Depósito realizado com sucesso! Seu novo saldo é: R$" + conta.getSaldo());
        }
    }
}
