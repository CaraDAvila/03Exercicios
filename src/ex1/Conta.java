package ex1;

public class Conta {
    String nome;
    int numero;
    double saldo;

    public void depositar(double valor) {
        saldo = saldo + valor;
    }

    public void sacar(double valor) {
        saldo = saldo - valor;

    }


}