public class ProcesoCPU extends Proceso {
    private int nivelCarga;

    public ProcesoCPU(int pid, String nombre, int nivelCarga) {
        super(pid, nombre);
        this.nivelCarga = Math.max(0, Math.min(100, nivelCarga));
    }

    public int getNivelCarga() { return nivelCarga; }
    public void setNivelCarga(int nivelCarga) {
        this.nivelCarga = Math.max(0, Math.min(100, nivelCarga));
    }

    @Override
    public String ejecutar() {
        return String.format("ProcesoCPU (PID %d) ejecutando tareas intensivas (carga %d%%).",
                pid, nivelCarga);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | nivelCarga=%d%%", nivelCarga);
    }
}
