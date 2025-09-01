public class Cita {
    public String fecha;
    public String hora;
    public String motivo;
    public Mascota mascota;

    // Constructor de la clase Cita
    public Cita(String fecha, String hora, String motivo, Mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.mascota = mascota;
    }

    // Método para mostrar la información de la cita
    public void mostrarCita() {
        System.out.println("Cita para " + mascota.nombre + " (" + mascota.tipoAnimal + ") el " + fecha + " a las " + hora + " por " + motivo + ".");
    }
}