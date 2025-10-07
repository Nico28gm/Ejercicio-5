public class ProcesoIO extends Proceso {
    private String dispositivo;

    public ProcesoIO(int pid, String nombre, String dispositivo) {
        super(pid, nombre);
        this.dispositivo = (dispositivo == null || dispositivo.isEmpty()) ? "Desconocido" : dispositivo;
    }

    public String getDispositivo() { return dispositivo; }
    public void setDispositivo(String dispositivo) {
        this.dispositivo = (dispositivo == null || dispositivo.isEmpty()) ? "Desconocido" : dispositivo;
    }

    @Override
    public String ejecutar() {
        return String.format("ProcesoIO (PID %d) realizando operaciones I/O con dispositivo: %s.",
                pid, dispositivo);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | dispositivo=%s", dispositivo);
    }
}
