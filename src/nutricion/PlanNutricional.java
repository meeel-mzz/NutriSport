package nutricion;

public class PlanNutricional {

    private double objetivoCalorias;
    private double objetivoProteinas;
    private double objetivoCarbohidratos;
    private double objetivoGrasas;

    public PlanNutricional(double objetivoCalorias,
                           double objetivoProteinas,
                           double objetivoCarbohidratos,
                           double objetivoGrasas) {

        actualizarObjetivos(objetivoCalorias, objetivoProteinas,
                objetivoCarbohidratos, objetivoGrasas);
    }

    public void actualizarObjetivos(double objetivoCalorias,
                                    double objetivoProteinas,
                                    double objetivoCarbohidratos,
                                    double objetivoGrasas) {

        if (!esValido(objetivoCalorias) || objetivoCalorias <= 0
                || !esValido(objetivoProteinas)
                || !esValido(objetivoCarbohidratos)
                || !esValido(objetivoGrasas)) {

            throw new IllegalArgumentException("Los objetivos no son validos");
        }

        this.objetivoCalorias = objetivoCalorias;
        this.objetivoProteinas = objetivoProteinas;
        this.objetivoCarbohidratos = objetivoCarbohidratos;
        this.objetivoGrasas = objetivoGrasas;
    }

    private boolean esValido(double valor) {
        return !Double.isNaN(valor) && !Double.isInfinite(valor) && valor >= 0;
    }

    public double getObjetivoCalorias() {
        return objetivoCalorias;
    }

    public double getObjetivoProteinas() {
        return objetivoProteinas;
    }

    public double getObjetivoCarbohidratos() {
        return objetivoCarbohidratos;
    }

    public double getObjetivoGrasas() {
        return objetivoGrasas;
    }

    public double obtenerCaloriasRestantes(RegistroComida registro) {
        validarRegistro(registro);
        return objetivoCalorias - registro.calcularCalorias();
    }

    public double obtenerProteinasRestantes(RegistroComida registro) {
        validarRegistro(registro);
        return objetivoProteinas - registro.calcularProteinas();
    }

    public double obtenerCarbohidratosRestantes(RegistroComida registro) {
        validarRegistro(registro);
        return objetivoCarbohidratos - registro.calcularCarbohidratos();
    }

    public double obtenerGrasasRestantes(RegistroComida registro) {
        validarRegistro(registro);
        return objetivoGrasas - registro.calcularGrasas();
    }

    private void validarRegistro(RegistroComida registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo");
        }
    }

    public void mostrarPlan() {

        System.out.println("=== PLAN NUTRICIONAL ===");
        System.out.println("Objetivo de calorias: " + objetivoCalorias);
        System.out.println("Objetivo de proteinas: " + objetivoProteinas + " g");
        System.out.println("Objetivo de carbohidratos: " + objetivoCarbohidratos + " g");
        System.out.println("Objetivo de grasas: " + objetivoGrasas + " g");
    }
}