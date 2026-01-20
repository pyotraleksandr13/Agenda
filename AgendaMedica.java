import java.util.Scanner;

public class AgendaMedica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Doctor doctor = new Doctor("Dra. Luna", "V-12345678", "Dermatología");
        Paciente paciente = null;
        Cita cita = null;

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Agendar cita");
            System.out.println("3. Confirmar cita");
            System.out.println("4. Consultar historial");
            System.out.println("5. Cancelar cita");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: "); String n = scanner.nextLine();
                    System.out.print("Cédula: "); String c = scanner.nextLine();
                    System.out.print("Teléfono: "); String t = scanner.nextLine();
                    paciente = new Paciente(n, c, t);
                    System.out.println("Registrado.");
                    break;

                case 2:
                    if (paciente == null) {
                        System.out.println("Primero registra un paciente.");
                    } else {
                        System.out.print("Fecha: "); String f = scanner.nextLine();
                        System.out.print("Hora: "); String h = scanner.nextLine();
                        doctor.agendarCita(f, h);
                        cita = new Cita(f, h, doctor, paciente);
                        cita.mostrarCita();
                    }
                    break;

                case 3:
                    if (cita != null) cita.confirmarCita();
                    else System.out.println("No hay cita.");
                    break;

                case 6:
                    salir = true;
                    break;
            }
        }
        scanner.close();
    }
}