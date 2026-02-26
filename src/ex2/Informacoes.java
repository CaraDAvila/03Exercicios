package ex2;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Informacoes {
    public static void main(String[] args) {

        Paciente pac = new Paciente();

        Scanner inp = new Scanner(System.in);

        DecimalFormat df = new DecimalFormat();
        double[] alvo = pac.frequenciaAlvo();

        System.out.println("--PACIENTE--");
        System.out.print("Nome: ");
        pac.nome = inp.nextLine();

        System.out.print("Idade: ");
        pac.idade = inp.nextInt();

        System.out.println("--INFORMACOES--");
        System.out.print("[" + pac.nome + "]");
        System.out.println(":" + pac.idade + "");
        System.out.println("- frequencia maxima: " + pac.frequenciaMax());
        System.out.println("- frequencia alvo: " + alvo[0] + " / " + alvo[1]);

    }
}
