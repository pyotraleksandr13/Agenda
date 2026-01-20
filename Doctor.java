public class Doctor extends Persona implements Agendable {
    private String especialidad;

    public Doctor(String nombre, String cedula, String especialidad) {
        super(nombre, cedula);
        this.especialidad = especialidad;
    }

    @Override
    public void agendarCita(String fecha, String hora) {
        
        System.out.println("Cita registrada con el Dr. " + getNombre() + 
                           " (" + especialidad + ") el " + fecha + " a las " + hora);
    }
}
    

