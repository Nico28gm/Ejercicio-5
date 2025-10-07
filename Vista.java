import java.util.List;

public class Vista {

    public String mostrarMenu() {
        return """
                === SIMULADOR DE PROCESOS ===
                1) Listar procesos
                2) Ejecutar procesos
                3) Salir
                Elija una opción (1-3): """;
    }

    public String solicitarPrioridadOpcional() { return "¿Desea ejecutar con prioridad? 1=SÍ  2=NO : "; }
    public String solicitarPrioridad() { return "Ingrese prioridad (entero): "; }

    public String construirListado(List<Proceso> lista) {
        if (lista.isEmpty()) return "No hay procesos registrados.";
        StringBuilder sb = new StringBuilder("Procesos registrados:\n");
        for (Proceso p : lista) sb.append("- ").append(p.toString()).append("\n");
        return sb.toString();
    }

    public String construirResultadosEjecucion(List<String> resultados) {
        if (resultados.isEmpty()) return "No hay procesos a ejecutar.";
        StringBuilder sb = new StringBuilder("Resultados de ejecución:\n");
        for (String r : resultados) sb.append("- ").append(r).append("\n");
        return sb.toString();
    }
}
