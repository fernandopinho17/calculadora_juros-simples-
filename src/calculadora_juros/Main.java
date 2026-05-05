package calculadora_juros;

import calculadora_juros.Juros;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Juros j = new Juros();

        System.out.println("Digite o capital:");
        BigDecimal capital = entrada.nextBigDecimal();

        System.out.println("Digite a taxa (%):");
        double taxa = entrada.nextDouble();

        System.out.println("Digite o tempo:");
        double tempo = entrada.nextDouble();

        BigDecimal resultado = j.calcularJuros(capital, taxa, tempo);

        System.out.println("calculadora_juros.Juros: " + resultado);

        entrada.close();
    }
}