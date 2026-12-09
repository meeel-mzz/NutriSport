package nutricion;

public class Alimento {
    private String nombre;
    private double calorias;
    private double proteinas;
    private double carbohidratos;
    private double grasas;

    public Alimento(String nombre, double calorias, double proteinas,
                    double carbohidratos, double grasas) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

        if (!esValido(calorias) || !esValido(proteinas)
                || !esValido(carbohidratos) || !esValido(grasas)) {
            throw new IllegalArgumentException("Los valores nutricionales no son validos");
        }

        this.nombre = nombre.trim();
        this.calorias = calorias;
        this.proteinas = proteinas;
        this.carbohidratos = carbohidratos;
        this.grasas = grasas;
    }

    private boolean esValido(double valor) {
        return !Double.isNaN(valor) && !Double.isInfinite(valor) && valor >= 0;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCalorias() {
        return calorias;
    }

    public double getProteinas() {
        return proteinas;
    }

    public double getCarbohidratos() {
        return carbohidratos;
    }

    public double getGrasas() {
        return grasas;
    }

    public void mostrarInformacion() {
        System.out.println("Alimento: " + nombre);
        System.out.println("Calorias: " + calorias + " kcal");
        System.out.println("Proteinas: " + proteinas + " g");
        System.out.println("Carbohidratos: " + carbohidratos + " g");
        System.out.println("Grasas: " + grasas + " g");
    }
	}
