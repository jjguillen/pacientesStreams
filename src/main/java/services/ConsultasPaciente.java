package services;

import lombok.Data;
import models.Paciente;

import java.util.*;
import java.util.stream.Collectors;

@Data
public class ConsultasPaciente {

    private List<Paciente> consultas;

    public ConsultasPaciente(List<Paciente> consultas) {
        this.consultas = consultas;
    }


    /**
     * Mostrar los pacientes con edad superior a 60 años, ordenados de mayor a menor edad.
     * @return
     */
    public List<Paciente> consultarPacientesMayor60OrderByEdad() {
        return consultas.stream()
                .filter(p -> p.getEdad() > 60)
                .sorted(Comparator.comparing(Paciente::getEdad).reversed())
                .toList();
    }

    /**
     * Obtener la lista de pacientes que han sido derivados, ordenados alfabéticamente por nombre.
     * @return
     */
    public List<Paciente> getPacientesDerivadosOrderByNombre() {
        return consultas.stream()
                .filter(Paciente::isDerivado)
                .sorted(Comparator.comparing(Paciente::getNombre))
                .toList();
    }

    /**
     * Obtener los nombres de los pacientes atendidos en Cardiología , sin repeticiones
     * @return
     */
    public List<String> getNombresPacientesCardiologia() {
        return consultas.stream()
                .filter(p -> p.getEspecialidad().equals("Cardiología"))
                .map(Paciente::getNombre)
                .distinct()
                .toList();
    }

    /**
     * Buscar el primer paciente registrado del municipio Sevilla
     * @return
     */
    public Optional<Paciente> getPrimeraConsultaPacienteDeSevilla() {
        return consultas.stream()
                .filter(p -> p.getMunicipio().equals("San Rafael"))
                .findFirst();
    }

    /**
     * Mostrar los 10 pacientes con mayor tiempo de espera, de mayor a menor.
     * @return
     */
    public List<Paciente> getTopPacientesTiempoEspera() {
        return consultas.stream()
                .sorted(Comparator.comparing(Paciente::getTiempoEsperaMin).reversed())
                .limit(10)
                .toList();
    }

    public double getTiempoEsperaMedio() {
        return consultas.stream()
                .mapToInt(Paciente::getTiempoEsperaMin)
                .average()
                .orElse(0);
    }

    /**
     * Obtener las siguientes estadísticas sobre la edad de los pacientes
     * @return
     */
    public IntSummaryStatistics getEstadisticasEdadPacientes() {
        return consultas.stream()
                .collect(Collectors.summarizingInt(Paciente::getEdad));
    }

    /**
     * Crear un mapa donde la clave sea la especialidad y el valor sea el número de consultas
     * realizadas de esa especialidad.
     * @return
     */
    public Map<String, Long> getNumeroConsultasPorEspecialidad() {
        return consultas.stream()
                .collect(Collectors.groupingBy(Paciente::getEspecialidad, Collectors.counting()));
    }


    /**
     * Crear un mapa donde la clave sea el municipio y el valor sea el número de pacientes atendidos
     * en ese municipio
     * @return
     */
    public Map<String, Long> getNumeroConsultasPorMunicipio() {
        return consultas.stream()
                .collect(Collectors.groupingBy(Paciente::getMunicipio, Collectors.counting()));
    }

    /**
     * Obtener el tiempo de espera medio de cada especialidad
     * @return
     */
    public Map<String, Double> getTiempoEsperaMedioPorEspecialidad() {
        return consultas.stream()
                .collect(Collectors.groupingBy(Paciente::getEspecialidad,
                                Collectors.averagingInt(Paciente::getTiempoEsperaMin)));
    }

    /**
     * Crear un mapa con el número de pacientes derivados agrupados por especialidad.
     * @return
     */
    public Map<String, Long> getNumeroPacientesDerivadosAgrupadosPorEspecialidad() {
        return consultas.stream()
                .filter(Paciente::isDerivado)
                .collect(Collectors.groupingBy(Paciente::getEspecialidad, Collectors.counting()));
    }

    /**
     * Crear un mapa donde la clave sea el mes de consulta (valor numérico del 1 al 12) y el valor sea
     * el número de consultas de ese mes
     * @return
     */
    public Map<Integer, Long> getNumeroConsultasPorMes() {
        return consultas.stream()
                .collect(Collectors.groupingBy(p -> p.getFechaConsulta().getMonthValue(),
                                                Collectors.counting()));
    }

    /**
     * Obtener la especialidad que más pacientes ha derivado
     * @return
     */
    public String getEspecialidadConMasPacientesDerivados() {
        return consultas.stream()
                .filter(Paciente::isDerivado)
                .collect(Collectors.groupingBy(Paciente::getEspecialidad, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    /**
     * Verificar si todos los pacientes atendidos en Pediatría tienen menos de 15 años.
     * @return
     */
    public boolean todosPacientesPediatriaMenores15() {
        return consultas.stream()
                .filter(p -> p.getEspecialidad().equals("Pediatría"))
                .allMatch(p -> p.getEdad() < 15);
    }

    /**
     * Calcular qué porcentaje del total de pacientes han sido derivados a otro especialista.
     * @return
     */
    public double getPorcentajePacientesDerivados() {
        return (double) consultas.stream()
                .filter(Paciente::isDerivado)
                .count() / consultas.size() * 100;
    }



}
