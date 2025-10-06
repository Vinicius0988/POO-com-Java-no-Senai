import java.util.*;

public class Conta {
    int numeroConta;
    String nomeCliente;
    double saldo = 0.0;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double novoSaldo) {
    this.saldo = novoSaldo;
    }


    public String getName() {
        return nomeCliente;
    }


    public void registrar(Scanner sc) {
        System.out.print("Digite o numero da conta: ");
        this.numeroConta = sc.nextInt();

        sc.nextLine(); 

        System.out.print("Digite o nome do cliente: ");
        this.nomeCliente = sc.nextLine();

        System.out.println("Digite o saldo inicial: ");
        this.saldo = sc.nextDouble();

        System.out.println("Conta registrada com sucesso!");
    }

}
