import java.util.Scanner;

public class Veterinaria {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Mascota[] mascotas = new Mascota[3]; 
        
        for (int i = 0; i < mascotas.length; i++) {
            System.out.println("Ingrese los datos de la mascota " + (i + 1));
            
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Tipo de animal (perro, gato, etc.): ");
            String tipoAnimal = scanner.nextLine();
            
            System.out.println("Es un: " + tipoAnimal);
            System.out.print("Edad: ");
            int edad = scanner.nextInt();
            scanner.nextLine();  

            mascotas[i] = new Mascota(nombre, tipoAnimal, edad);
        }

        
        Cita[] citas = new Cita[2]; 
        
        for (int i = 0; i < citas.length; i++) {
            System.out.println("\nIngrese los datos de la cita " + (i + 1));

            System.out.print("Fecha (dd-MM-yyyy): ");
            String fecha = scanner.nextLine();

            System.out.print("Hora (HH:mm AM/PM): ");
            String hora = scanner.nextLine();

            System.out.print("Motivo de la cita: ");
            String motivo = scanner.nextLine();
            
            // Seleccionamos una mascota para esta cita
            System.out.print("Seleccione una mascota para la cita (0-" + (mascotas.length - 1) + "): ");
            int indiceMascota = scanner.nextInt();
            scanner.nextLine();  // Limpiar el buffer de la entrada
            
            // Crear la cita
            citas[i] = new Cita(fecha, hora, motivo, mascotas[indiceMascota]);
        }

        // Mostrar las citas registradas
        System.out.println("\nListado de citas:");
        for (Cita cita : citas) {
            cita.mostrarCita();
        }
        
        scanner.close();
    }
}