public class Cita {
    private String fecha;
    private String hora;
    private Doctor doctor;
    private Paciente paciente;

    public Cita(String fecha, String hora, Doctor doctor, Paciente paciente) {
        this.fecha = fecha;
        this.hora = hora;
        this.doctor = doctor;
        this.paciente = paciente;
    }

    public void mostrarCita() {
        System.out.println("Fecha: " + fecha + " | Hora: " + hora);
        System.out.println("Doctor: " + doctor.getNombre());
        System.out.println("Paciente: " + paciente.getNombre());
    }

    public void confirmarCita() {
        System.out.println("Cita confirmada para " + paciente.getNombre());
    }
}
    

