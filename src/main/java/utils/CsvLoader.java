package utils;

import models.Paciente;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {
    private static final Logger log = LoggerFactory.getLogger(CsvLoader.class);

    public static List<Paciente> cargarPacientes() {

        Path ruta = Paths.get("src/main/resources/pacientes.csv");
        log.info("Cargando viajeros desde {}", ruta);
        List<Paciente> consultas = new ArrayList<>();

        try {
            //Leer todas las filas del fichero pacientes.csv
            List<String> filas = Files.readAllLines(ruta);

            //Eliminar la primera fila (encabezado)
            filas.removeFirst();

            //Convertir cada fila String a un objeto Venta
            filas.forEach( l -> {
                List<String> campos = List.of(l.split(","));
                //Añadimos a List<Venta> un objeto nuevo Venta a partir de la fila
                consultas.add(new Paciente(
                        Long.parseLong(campos.get(0)),
                        campos.get(1),
                        Integer.parseInt(campos.get(2)),
                        campos.get(3),
                        campos.get(4),
                        campos.get(5),
                        LocalDate.parse(campos.get(6)),
                        Integer.parseInt(campos.get(7)),
                        Boolean.parseBoolean(campos.get(8).trim())
                ));
                log.debug("Paciente cargado: {}", campos.get(1));
            });

        } catch (IOException e) {
            log.error("Error al leer el fichero CSV", e);
            throw new RuntimeException(e);
        }

        return consultas;
    }

}
