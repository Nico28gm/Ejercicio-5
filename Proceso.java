public abstract class Proceso {
    protected int pid;
    protected String nombre;

    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
    }

    public int getPid() { return pid; }
    public void setPid(int pid) { this.pid = pid; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public abstract String ejecutar();

    public String ejecutar(int prioridad) {
        return String.format("PID %d - %s ejecutando con prioridad %d. -> %s",
                pid, nombre, prioridad, ejecutar());
    }

    @Override
    public String toString() {
        return String.format("PID: %d | Nombre: %s | Tipo: %s",
                pid, nombre, this.getClass().getSimpleName());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Proceso)) return false;
        Proceso otro = (Proceso) obj;
        return this.pid == otro.pid;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(pid);
    }
}
