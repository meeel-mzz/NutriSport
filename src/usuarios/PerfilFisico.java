package usuarios;

public class PerfilFisico {

    private int edad;
    private double estatura;
    private String nivelActividad;
    private String objetivo;

    public PerfilFisico(int edad, double estatura,
                        String nivelActividad, String objetivo) {
        this.edad = edad;
        this.estatura = estatura;
        this.nivelActividad = nivelActividad;
        this.objetivo = objetivo;
    }

    public int getEdad() {
        return edad;
    }

    public double getEstatura() {
        return estatura;
    }

    public String getNivelActividad() {
        return nivelActividad;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public double calcularIMC(double peso)  {
        double estaturaMetros = estatura / 100.0;
        return peso / (estaturaMetros * estaturaMetros);
    }
}
