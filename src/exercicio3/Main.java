package exercicio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Professor professor = new Professor();
        professor.totalDeAulas = 40;
        professor.valorAula = 220;

        System.out.println(professor.calcularSalario());
    }
}
