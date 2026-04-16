import models.Paciente;
import services.ConsultasPaciente;
import utils.CsvLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    static void main() {

        List<Paciente> consultas = CsvLoader.cargarPacientes();
        ConsultasPaciente cp = new ConsultasPaciente(new ArrayList<>(consultas));

        //CONSULTAS
        IO.println("--- 1. ---");
        cp.consultarPacientesMayor60OrderByEdad().forEach(IO::println);

        IO.println("--- 2. ---");
        cp.getPacientesDerivadosOrderByNombre().forEach(IO::println);

        IO.println("--- 3. ---");
        cp.getNombresPacientesCardiologia().forEach(IO::println);

        IO.println("--- 4. ---");
        cp.getPrimeraConsultaPacienteDeSevilla().ifPresent(IO::println);

        IO.println("--- 5. ---");
        cp.getTopPacientesTiempoEspera().forEach(IO::println);

        IO.println("--- 6. ---");
        IO.println("Tiempo medio de espera: " + cp.getTiempoEsperaMedio() + " minutos");

        IO.println("--- 7. ---");
        IO.println("Estadísticas edad pacientes: " + cp.getEstadisticasEdadPacientes());

        IO.println("--- 8. ---");
        cp.getNumeroConsultasPorEspecialidad().forEach((k, v) -> IO.println(k + ": " + v));

        IO.println("--- 9. ---");
        cp.getNumeroConsultasPorMunicipio().forEach((k, v) -> IO.println(k + ": " + v));

        IO.println("--- 10. ---");
        cp.getTiempoEsperaMedioPorEspecialidad()
                .forEach((k, v) ->
                        IO.println(k + ": " + String.format(Locale.US, "%.2f", v)));

        IO.println("--- 11. ---");
        cp.getNumeroPacientesDerivadosAgrupadosPorEspecialidad().forEach((k, v) -> IO.println(k + ": " + v));

        IO.println("--- 12. ---");
        cp.getNumeroConsultasPorMes().forEach((k, v) -> IO.println(k + ": " + v));

        IO.println("--- 13. ---");
        IO.println("Especialidad con más pacientes derivados: " + cp.getEspecialidadConMasPacientesDerivados());

        IO.println("--- 14. ---");
        if (cp.todosPacientesPediatriaMenores15()) {
            IO.println("Todos los pacientes de Pediatría son menores de 15 años");
        } else {
            IO.println("No todos los pacientes de Pediatría son menores de 15 años");
        }

        IO.println("--- 15. ---");
        IO.println("Porcentaje de pacientes derivados: " + cp.getPorcentajePacientesDerivados() + "%");


    }
}
