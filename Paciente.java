public class Paciente extends Persona {
    private String telefono;

    public Paciente(String nombre, String cedula, String telefono) {
        super(nombre, cedula);
        this.telefono = telefono;
    }

    // Usamos el teléfono aquí para que desaparezca la advertencia
    @Override
    public void saludar() {
        System.out.println("Hola, soy el paciente " + getNombre() + " y mi contacto es: " + telefono);
    }

    public void consultarHistorial() {
        System.out.println("Mostrando historial médico de " + getNombre() + "...");
    }

    public void cancelarCita() {
        System.out.println(getNombre() + " ha cancelado su cita.");
    }
}
    

