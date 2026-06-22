public class SalaHospital {
    private Paciente[] pacientes;
    private int cantReal;

    public SalaHospital(int capacidad) {
        this.pacientes = new Paciente[capacidad];
        this.cantReal = 0;
    }

    public boolean incorporarPaciente(Paciente p) {
        if (cantReal < pacientes.length) {
            pacientes[cantReal] = p;
            cantReal++;
            return true;
        }
        return false; // Sala llena
    }

    public int obtenerSemanasGestacion(String nombrePaciente) {
        for (int i = 0; i < cantReal; i++) {
            if (pacientes[i].getNombre().equalsIgnoreCase(nombrePaciente)) {
                return pacientes[i].getSemanasGestacion();
            }
        }
        return -1; // Paciente no encontrado
    }

    public String obtenerNombrePacienteMayorTemperatura() {
        if (cantReal == 0) {
            return "No hay pacientes en la sala.";
        }

        double mayorTemperatura = -1.0;
        String nombrePaciente = "";

        for (int i = 0; i < cantReal; i++) {
            if (pacientes[i].getTemperatura() > mayorTemperatura) {
                mayorTemperatura = pacientes[i].getTemperatura();
                nombrePaciente = pacientes[i].getNombre();
            }
        }
        return nombrePaciente;
    }

    public int contarPacientesTemperaturaNormal() {
        int contador = 0;
        for (int i = 0; i < cantReal; i++) {
            if (pacientes[i].esTemperaturaNormal()) {
                contador++;
            }
        }
        return contador;
    }

    // Método para mostrar todos los pacientes (útil para depuración)
    public void mostrarPacientes() {
        if (cantReal == 0) {
            System.out.println("La sala está vacía.");
            return;
        }
        System.out.println("Pacientes en la sala:");
        for (int i = 0; i < cantReal; i++) {
            System.out.println(pacientes[i]);
        }
    }
}
