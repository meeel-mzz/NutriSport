
package bitacora;

import bitacora.repository.ArchivoBitacora;
import bitacora.model.RegistroBitacora;
import java.time.LocalDate;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PruebaArchivoBitacora {

    public static void main(String[] args) throws IOException {

        String nombreArchivo = "datos/prueba_bitacora.txt";
        Path ruta = Path.of(nombreArchivo);

        Files.deleteIfExists(ruta);

        ArchivoBitacora archivo =
                new ArchivoBitacora(nombreArchivo);

        RegistroBitacora registro = new RegistroBitacora(
                1, 1, LocalDate.now(),
                RegistroBitacora.ALIMENTACION,
                "Registro de prueba",
                389, 16.9, 66.3, 6.9, 0
        );

        archivo.guardar(registro);

        Files.writeString(
                ruta,
                "ESTA|LINEA|ES|INVALIDA\n",
                java.nio.file.StandardOpenOption.APPEND
        );

        List<RegistroBitacora> registros =
                archivo.leerTodos();

        System.out.println(
                "Registros validos recuperados: "
                + registros.size());

        for (RegistroBitacora recuperado : registros) {
            System.out.println(
                    recuperado.getDescripcion());
        }

        Files.deleteIfExists(ruta);
    }
}
