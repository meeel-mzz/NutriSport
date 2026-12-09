package nutricion;

import java.util.ArrayList;
import java.util.List;

public class RegistroComida {

    private List<DetalleAlimento> alimentos;

    private static class DetalleAlimento {

        private Alimento alimento;
        private double cantidadGramos;

        public DetalleAlimento(Alimento alimento, double cantidadGramos) {
            this.alimento = alimento;
            this.cantidadGramos = cantidadGramos;
        }
    }

    public RegistroComida() {
        alimentos = new ArrayList<>();
    }

    public void agregarAlimento(Alimento alimento, double cantidadGramos) {

        if (alimento == null) {
            throw new IllegalArgumentException("El alimento no puede ser nulo");
        }

        if (Double.isNaN(cantidadGramos)
                || Double.isInfinite(cantidadGramos)
                || cantidadGramos <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }

        alimentos.add(new DetalleAlimento(alimento, cantidadGramos));
    }

    public void eliminarAlimento(int indice) {

        if (indice < 0 || indice >= alimentos.size()) {
            throw new IndexOutOfBoundsException("Indice de alimento no valido");
        }

        alimentos.remove(indice);
    }

    public Alimento obtenerAlimento(int indice) {

        if (indice < 0 || indice >= alimentos.size()) {
            throw new IndexOutOfBoundsException("Indice de alimento no valido");
        }

        return alimentos.get(indice).alimento;
    }

    public double obtenerCantidadGramos(int indice) {

        if (indice < 0 || indice >= alimentos.size()) {
            throw new IndexOutOfBoundsException("Indice de alimento no valido");
        }

        return alimentos.get(indice).cantidadGramos;
    }

    public int obtenerCantidadAlimentos() {
        return alimentos.size();
    }

    public double calcularCalorias() {

        double total = 0;

        for (DetalleAlimento detalle : alimentos) {
            total += detalle.alimento.getCalorias()
                    * detalle.cantidadGramos / 100.0;
        }

        return total;
    }

    public double calcularProteinas() {

        double total = 0;

        for (DetalleAlimento detalle : alimentos) {
            total += detalle.alimento.getProteinas()
                    * detalle.cantidadGramos / 100.0;
        }

        return total;
    }

    public double calcularCarbohidratos() {

        double total = 0;

        for (DetalleAlimento detalle : alimentos) {
            total += detalle.alimento.getCarbohidratos()
                    * detalle.cantidadGramos / 100.0;
        }

        return total;
    }

    public double calcularGrasas() {

        double total = 0;

        for (DetalleAlimento detalle : alimentos) {
            total += detalle.alimento.getGrasas()
                    * detalle.cantidadGramos / 100.0;
        }

        return total;
    }

    public void mostrarRegistro() {

        for (int i = 0; i < alimentos.size(); i++) {

            DetalleAlimento detalle = alimentos.get(i);

            System.out.println((i + 1) + ". "
                    + detalle.alimento.getNombre()
                    + " - " + detalle.cantidadGramos + " g");
        }

        System.out.println("Calorias totales: " + calcularCalorias());
        System.out.println("Proteinas totales: " + calcularProteinas());
        System.out.println("Carbohidratos totales: " + calcularCarbohidratos());
        System.out.println("Grasas totales: " + calcularGrasas());
    }
}
