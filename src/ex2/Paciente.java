package ex2;

public class Paciente {
    String nome;
    int idade;

    public int frequenciaMax() {
        return 220 - idade;
    }

    public double[] frequenciaAlvo() {
        double[] alvo = new double[2];
        int freqmax = frequenciaMax();

        alvo[0] = freqmax * 0.5;
        alvo[1] = freqmax * 0.85;
        return alvo;
    }

}

