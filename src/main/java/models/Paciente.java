package models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class Paciente {

    private long id;
    private String nombre;
    private int edad;
    private String sexo;
    private String municipio;
    private String especialidad;
    private LocalDate fechaConsulta;
    private int tiempoEsperaMin;
    private boolean derivado;

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("ID: ");
        sb.append(id);
        sb.append(" | ").append(nombre);
        sb.append(" | ").append(edad).append(" años");
        sb.append(" | ").append(sexo);
        sb.append(" | ").append(municipio);
        sb.append(" | ").append(especialidad);
        sb.append(" | ").append(fechaConsulta);
        sb.append(" | ").append("Espera: ").append(tiempoEsperaMin).append(" min");
        if (derivado)
            sb.append(" | ").append("Derivado: ").append("si");
        else
            sb.append(" | ").append("Derivado: ").append("no");

        return sb.toString();
    }
}
