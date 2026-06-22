public class Paciente {
    private String nombre;
    private String fechaNacimiento;
    private int semanasGestacion;
    private double temperatura;

    public Paciente(String nombre, String fechaNacimiento, int semanasGestacion, double temperatura) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.semanasGestacion = semanasGestacion;
        this.temperatura = temperatura;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSemanasGestacion() {
        return semanasGestacion;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    // Asumiendo que una temperatura normal es < 37.5 grados Celsius
    public boolean esTemperaturaNormal() {
        return this.temperatura < 37.5;
    }

    @Override
    public String toString() {
        return "Paciente{" +
               "nombre='" + nombre + '\'' +
               ", semanasGestacion=" + semanasGestacion +
               ", temperatura=" + temperatura +
               '}';
    }
}
