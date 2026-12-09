package bitacora.repository;

import bitacora.model.RegistroBitacora;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArchivoBitacora {

     private final Path rutaArchivo;
     
    public ArchivoBitacora(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del archivo es obligatorio");
        }

        rutaArchivo = Paths.get(nombreArchivo);
    }

    public void guardar(RegistroBitacora registro) throws IOException {
        if (registro == null) {
            throw new IllegalArgumentException(
                    "El registro no puede ser nulo");
        }

        Path carpeta = rutaArchivo.getParent();

        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(
                rutaArchivo,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            escritor.write(convertirATexto(registro));
            escritor.newLine();
        }
    }

  
public List<RegistroBitacora> leerTodos() throws IOException {
    List<RegistroBitacora> registros = new ArrayList<>();

    if (!Files.exists(rutaArchivo)) {
        return registros;
    }

    try (BufferedReader lector = Files.newBufferedReader(rutaArchivo)) {
        String linea;
        int numeroLinea = 0;

        while ((linea = lector.readLine()) != null) {
            numeroLinea++;

            if (!linea.trim().isEmpty()) {
                try {
                    registros.add(convertirARegistro(linea));

                } catch (IllegalArgumentException
                        | java.time.format.DateTimeParseException e) {

                    System.err.println(
                            "Advertencia: registro invalido en la linea "
                            + numeroLinea + ". Se omitira.");
                }
            }
        }
    }

    return registros;
}

    private String convertirATexto(RegistroBitacora registro) {
        String descripcion = registro.getDescripcion()
                .replace("|", "/")
                .replace("\n", " ")
                .replace("\r", " ");

        return registro.getIdRegistro() + "|"
                + registro.getIdUsuario() + "|"
                + registro.getFecha() + "|"
                + registro.getTipo() + "|"
                + descripcion + "|"
                + registro.getCalorias() + "|"
                + registro.getProteinas() + "|"
                + registro.getCarbohidratos() + "|"
                + registro.getGrasas() + "|"
                + registro.getVolumenEntrenamiento();
    }

    private RegistroBitacora convertirARegistro(String linea) {
        String[] datos = linea.split("\\|", -1);

        if (datos.length != 10) {
            throw new IllegalArgumentException(
                    "El formato del registro en el archivo no es valido");
        }

        return new RegistroBitacora(
                Integer.parseInt(datos[0]),
                Integer.parseInt(datos[1]),
                LocalDate.parse(datos[2]),
                datos[3],
                datos[4],
                Double.parseDouble(datos[5]),
                Double.parseDouble(datos[6]),
                Double.parseDouble(datos[7]),
                Double.parseDouble(datos[8]),
                Double.parseDouble(datos[9])
        );
    }
}