package usuarios;

import java.time.LocalDate;

public class RegistroPeso {

    private double peso;
    private LocalDate fecha;

public RegistroPeso(double peso, LocalDate fecha) {
        this.peso = peso;
        this.fecha = fecha;
    }

public double getPeso() {
  return peso;
}

 public LocalDate getFecha() {
        return fecha;
    }

    public void mostrarRegistro() {
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Fecha: " + fecha);
    }
}
