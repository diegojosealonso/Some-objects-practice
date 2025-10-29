public class Profesor {
    private String nombre;
    private String modulo;
    private int anyoIncoporacion;

    public Profesor(String nombre, String modulo, int anyoIncoporacion) {
        this.nombre = nombre;
        this.modulo = modulo;
        this.anyoIncoporacion = anyoIncoporacion;
    }

    public Profesor(String nombre, int anyoIncoporacion) {
        this.nombre = nombre;
        this.modulo = "Programación";
        this.anyoIncoporacion = anyoIncoporacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public int getAnyoIncoporacion() {
        return anyoIncoporacion;
    }

    public void setAnyoIncoporacion(int anyoIncoporacion) {
        this.anyoIncoporacion = anyoIncoporacion;
    }

    public int getAnyos(){
        return 2025 - this.anyoIncoporacion;
    }

    @Override
    public String toString() {
        return this.nombre + ", profesor de " + this.modulo;
    }
}
