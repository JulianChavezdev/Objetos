public class Profesor {
    private String nombre;
    private String modulo;
    private int anyoincorporacion;

    public Profesor(String nombre, int anyoincorporacion, String modulo) {
        this.nombre = nombre;
        this.modulo = modulo;
        this.anyoincorporacion = anyoincorporacion;
    }

    public Profesor() {
    }

    public Profesor(String nombre, int anyoincorporacion) {
        this.nombre = nombre;
        this.modulo = "programacion";
        this.anyoincorporacion = anyoincorporacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnyoincorporacion() {
        return 2025 - this.anyoincorporacion ;
    }

    public void setAnyoincorporacion(int anyoincorporacion) {
        this.anyoincorporacion = anyoincorporacion;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    @Override
    public String toString() {
        return this.nombre+ ", profesor de "
                 + this.modulo ;
    }
}



