package usuarios;

import java.util.ArrayList;
import java.util.List;

public class HistorialPeso { 

    private List<RegistroPeso> registros;

    public HistorialPeso() {
        registros = new ArrayList<>();
    }

    public void agregarRegistro(RegistroPeso registro) {
        registros.add(registro);
    } 

    public List<RegistroPeso> obtenerRegistros() {
        return registros;
    }

    public double obtenerUltimoPeso() {
        if (registros.isEmpty()) {
            return 0;
        }

        return registros.get(registros.size() - 1).getPeso();
    }
public double calcularCambioPeso() {
        if (registros.size() < 2) {
            return 0;
        }

        double pesoInicial = registros.get(0).getPeso();
        double pesoActual = obtenerUltimoPeso();

        return pesoActual - pesoInicial;
    }
}
