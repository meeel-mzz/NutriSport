package nutricion;

public class CalculadoraNutricional {

    public double calcularCalorias(double proteinas,
                                   double carbohidratos,
                                   double grasas) {

        validarValores(proteinas, carbohidratos, grasas);

        return (proteinas * 4) + (carbohidratos * 4) + (grasas * 9);
    }

    public double calcularCalorias(Alimento alimento) {

        if (alimento == null) {
            throw new IllegalArgumentException("El alimento no puede ser nulo");
        }

        return calcularCalorias(
            alimento.getProteinas(),
            alimento.getCarbohidratos(),
            alimento.getGrasas()
        );
    }

    public double calcularCalorias(RegistroComida registro) {

        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo");
        }

        return calcularCalorias(
            registro.calcularProteinas(),
            registro.calcularCarbohidratos(),
            registro.calcularGrasas()
        );
    }

    public double calcularPorcentajeProteinas(double proteinas,
                                              double carbohidratos,
                                              double grasas) {

        double total = calcularCalorias(proteinas, carbohidratos, grasas);

        if (total == 0) {
            return 0;
        }

        return (proteinas * 4 / total) * 100;
    }

    public double calcularPorcentajeCarbohidratos(double proteinas,
                                                  double carbohidratos,
                                                  double grasas) {

        double total = calcularCalorias(proteinas, carbohidratos, grasas);

        if (total == 0) {
            return 0;
        }

        return (carbohidratos * 4 / total) * 100;
    }

    public double calcularPorcentajeGrasas(double proteinas,
                                           double carbohidratos,
                                           double grasas) {

        double total = calcularCalorias(proteinas, carbohidratos, grasas);

        if (total == 0) {
            return 0;
        }

        return (grasas * 9 / total) * 100;
    }

    private void validarValores(double proteinas,
                               double carbohidratos,
                               double grasas) {

        if (!esValido(proteinas) || !esValido(carbohidratos)
                || !esValido(grasas)) {

            throw new IllegalArgumentException(
                "Los valores nutricionales no son validos"
            );
        }
    }

    private boolean esValido(double valor) {
        return !Double.isNaN(valor)
                && !Double.isInfinite(valor)
                && valor >= 0;
    }
}