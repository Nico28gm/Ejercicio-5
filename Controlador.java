import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Controlador {
    private final List<Proceso> procesos;

    public Controlador() {
        this.procesos = new ArrayList<>();
        // Precarga de procesos automáticos 
        procesos.add(new ProcesoCPU(101, "Compilador", 80));
        procesos.add(new ProcesoIO(202, "GestorDisco", "Disco Duro"));
        procesos.add(new ProcesoCPU(103, "Renderizado3D", 95));
        procesos.add(new Daemon(304, "MonitorSistema", "Logging"));
        procesos.add(new ProcesoIO(205, "GestorRed", "Ethernet"));
    }

    public List<Proceso> listarOrdenadosPorPid() {
        List<Proceso> copia = new ArrayList<>(procesos);
        Collections.sort(copia, Comparator.comparingInt(Proceso::getPid));
        return copia;
    }

    public List<String> ejecutarTodos() {
        List<String> resultados = new ArrayList<>();
        for (Proceso p : procesos) resultados.add(p.ejecutar());
        return resultados;
    }

    public List<String> ejecutarTodos(int prioridad) {
        List<String> resultados = new ArrayList<>();
        for (Proceso p : procesos) resultados.add(p.ejecutar(prioridad));
        return resultados;
    }
}
