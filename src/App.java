import java.util.*;


public class App {
    public static void main(String[] args) throws Exception {
        Conta minhaConta = new Conta();
        Saque saqueobj = new Saque();
        Deposito depositarobj = new Deposito();

        Scanner sc = new Scanner(System.in);
        boolean rodando = true; 

        System.out.println("---- Inicio do Programa ----");

        while (rodando) {
           System.out.println(
            "------------------------------------\n" +
            "Qual operacao deseja realizar?\n" +
            "Digite 1 para Registrar\n" +
            "Digite 2 para Sacar\n" +
            "Digite 3 para Depositar\n" +
            "Digite 4 para Sair");

            int la = sc.nextInt();

            switch (la) {
                case 1:
                    minhaConta.registrar(sc);
                    break;
                case 2:
                    saqueobj.sacar(minhaConta, sc);
                    break;
                case 3:
                    depositarobj.depositar(minhaConta, sc);
                    break;
                case 4:
                    rodando = false;
                    System.out.println("---- Fim do Programa ----");
                    break;
                default:
                    System.out.println("Operacao invalida. Tente novamente.");
            }
        }
        sc.close();
    }
}
