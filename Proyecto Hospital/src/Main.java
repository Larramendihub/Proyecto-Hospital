public class Main {
    public static void main(String[] args) {
        System.out.println("--- Gestión de Sala de Hospital ---");

        // 1. Crear una sala de hospital con capacidad para 5 pacientes
        SalaHospital salaCovid = new SalaHospital(5);
        System.out.println("\nSala de hospital creada con capacidad para 5 pacientes.");

        // 2. Incorporar nuevas pacientes
        Paciente p1 = new Paciente("Ana", "10/01/1995", 30, 36.8);
        Paciente p2 = new Paciente("Beatriz", "05/03/1990", 32, 38.1);
        Paciente p3 = new Paciente("Carla", "20/07/1998", 28, 37.0);
        Paciente p4 = new Paciente("Diana", "15/02/1993", 35, 37.5);
        Paciente p5 = new Paciente("Elena", "01/06/1996", 29, 36.9);

        salaCovid.incorporarPaciente(p1);
        salaCovid.incorporarPaciente(p2);
        salaCovid.incorporarPaciente(p3);
        salaCovid.incorporarPaciente(p4);
        salaCovid.incorporarPaciente(p5);
        System.out.println("5 pacientes incorporadas a la sala.");

        // Intentar incorporar una sexta paciente (sala llena)
        Paciente p6 = new Paciente("Fabiola", "11/11/1991", 31, 37.2);
        if (!salaCovid.incorporarPaciente(p6)) {
            System.out.println("Intento de incorporar a Fabiola: Sala llena, no se pudo incorporar.");
        }

        // Mostrar todos los pacientes en la sala (para verificar)
        salaCovid.mostrarPacientes();

        // 3. Conocer semanas de gestación de una paciente
        String nombreBuscar = "Carla";
        int semanas = salaCovid.obtenerSemanasGestacion(nombreBuscar);
        if (semanas != -1) {
            System.out.println("\nSemanas de gestación de " + nombreBuscar + ": " + semanas);
        } else {
            System.out.println("\nPaciente " + nombreBuscar + " no encontrada.");
        }

        nombreBuscar = "Zoe"; // Paciente que no existe
        semanas = salaCovid.obtenerSemanasGestacion(nombreBuscar);
        if (semanas != -1) {
            System.out.println("Semanas de gestación de " + nombreBuscar + ": " + semanas);
        } else {
            System.out.println("Paciente " + nombreBuscar + " no encontrada.");
        }

        // 4. Conocer el nombre de la paciente de mayor temperatura
        String pacienteMayorTemp = salaCovid.obtenerNombrePacienteMayorTemperatura();
        System.out.println("\nPaciente con mayor temperatura: " + pacienteMayorTemp);

        // 5. Saber cuántas pacientes reportaron una temperatura normal
        int pacientesNormalTemp = salaCovid.contarPacientesTemperaturaNormal();
        System.out.println("\nCantidad de pacientes con temperatura normal (< 37.5): " + pacientesNormalTemp);

        // Modificar temperatura de una paciente y volver a verificar
        p4.setTemperatura(36.5); // Diana ahora tiene temperatura normal
        System.out.println("\nTemperatura de Diana modificada a 36.5.");
        pacientesNormalTemp = salaCovid.contarPacientesTemperaturaNormal();
        System.out.println("Cantidad de pacientes con temperatura normal (después de cambio): " + pacientesNormalTemp);
    }
}
