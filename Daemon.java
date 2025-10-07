public class Daemon extends Proceso {
    private String servicio;

    public Daemon(int pid, String nombre, String servicio) {
        super(pid, nombre);
        this.servicio = (servicio == null || servicio.isEmpty()) ? "ServicioDesconocido" : servicio;
    }

    public String getServicio() { return servicio; }
    public void setServicio(String servicio) {
        this.servicio = (servicio == null || servicio.isEmpty()) ? "ServicioDesconocido" : servicio;
    }

    @Override
    public String ejecutar() {
        return String.format("Daemon (PID %d) servicio '%s' ejecutándose en segundo plano.",
                pid, servicio);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | servicio=%s", servicio);
    }
}
