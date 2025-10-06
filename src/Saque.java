import java.util.*; 



public class Saque {
    public Object saldo;

    public void sacar (Conta conta, Scanner sc) {
        

        System.out.println("Olá, " + conta.getName() + 
        "\n! Seu saldo atual é: R$" + conta.getSaldo());
        System.out.println("Digite o valor que deseja sacar: ");
        double valorSaque = sc.nextDouble();

        double novoSaldo = conta.getSaldo() - (valorSaque + 5.00);
        if (valorSaque + 5.00 > conta.getSaldo()) {
            System.out.println("Saldo insuficiente para realizar o saque.");
        } else {
            conta.setSaldo(novoSaldo);
            System.out.println("Saque realizado com sucesso! Seu novo saldo é: R$" + conta.getSaldo());
        }
    }
}
