package ex1;

import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner inp = new Scanner(System.in);
        Conta c = new Conta();
        Random ran = new Random();
        DecimalFormat df = new DecimalFormat("#,##0.00");
        double valor;

        System.out.print("Correntista: ");
        c.nome = inp.next();
        c.numero = ran.nextInt(1000, 9999);

        System.out.print("Valor para deposito RS ");
        valor = inp.nextDouble();
        c.depositar(valor);

        System.out.println("Saldo atual RS " + df.format(c.saldo));

        System.out.print("Valor para saque RS ");
        valor = inp.nextDouble();
        c.sacar(valor);

        System.out.println("Saldo atual RS " + df.format(c.saldo));

    }
}