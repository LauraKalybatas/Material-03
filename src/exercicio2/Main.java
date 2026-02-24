package exercicio2;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Paciente paciente = new Paciente();
        Scanner sc = new Scanner(System.in);
        double[] alvo;

        System.out.print("Nome do paciente --> ");
        paciente.nome = sc.next();
        System.out.print("Idade do paciente --> ");
        paciente.idade = sc.nextInt();

        System.out.println("Frequencia máxima --> " + paciente.frequenciaMaxima());
        alvo = paciente.frequenciaAlvo();
        System.out.println("Intervalo de frequencia --> " + alvo[0] + ", " + alvo[1]);

        //axo q n eh boa pratica colocar assim..:
        //System.out.println("Intervalo de frequencia --> " + paciente.frequenciaAlvo()[0] + ", " + paciente.frequenciaAlvo()[1]);
    }
}
