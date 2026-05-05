package calculadora_juros;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Juros {

    public BigDecimal calcularJuros(BigDecimal capital, double taxa, double tempo) {

        BigDecimal taxaBD = BigDecimal.valueOf(taxa).divide(BigDecimal.valueOf(100));
        BigDecimal tempoBD = BigDecimal.valueOf(tempo);

        return capital
                .multiply(taxaBD)
                .multiply(tempoBD)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularMontante(BigDecimal capital, double taxa, double tempo) {

        BigDecimal juros = calcularJuros(capital, taxa, tempo);

        return capital
                .add(juros)
                .setScale(2, RoundingMode.HALF_UP);
    }
}