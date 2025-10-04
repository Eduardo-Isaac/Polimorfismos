import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase VistaConsola - VISTA en patrón MVC
 * Maneja TODA la interacción con el usuario
 */
public class VistaConsola {
    private Scanner scanner;
    
//constructor
    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }
    
//metodo mostrarMenu
    public void mostrarMenu() {
        System.out.println("1. Crear Proceso CPU");
        System.out.println("2. Crear Proceso I/O");
        System.out.println("3. Crear Proceso Daemon");
        System.out.println("4. Listar todos los procesos");
        System.out.println("5. Ejecutar todos los procesos");
        System.out.println("6. Eliminar proceso por PID");
        System.out.println("7. Salir");
    }
    
//metodo mostrarMensaje
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
//metodo mostrarError
    public void mostrarError(String mensaje) {
        System.out.println("❌ ERROR: " + mensaje);
    }

//metodo mostrarExito
    public void mostrarExito(String mensaje) {
        System.out.println("✓ " + mensaje);
    }
    
//metodo leerOpcion
    public int leerOpcion() {
        System.out.print("Seleccione una opción: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Opción inválida
        }
    }

//metodo leerTexto
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
    
//metodo leerEntero
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("ingresa un numero válido.");
            }
        }
    }
    
    /**
     * Muestra la lista de procesos
     * @param procesos Lista de procesos a mostrar
     */
    public void mostrarProcesos(ArrayList<Proceso> procesos) {
        if (procesos.isEmpty()) {
            System.out.println("No hay procesos registrados en el sistema");
            return;
        }
        

        System.out.println("Procesos registrados (" + procesos.size() + ")");
        
        for (Proceso proceso : procesos) {
            System.out.println(proceso.toString());
        }
    }
    
//metodo mostrarProceso
    public void mostrarProceso(Proceso proceso) {
        System.out.println("\n" + proceso.toString());
    }
    
//metodo mostrarMensajes
    public void mostrarMensajes(ArrayList<String> mensajes) {
        System.out.println();
        for (String mensaje : mensajes) {
            System.out.println(mensaje);
        }
    }
    
//metodo mostrarDespedida
    public void mostrarDespedida() {
        System.out.println("gracias por usar el simulador de SO");
        System.out.println("Adios");
    }
    
//metodo cerrar
    public void cerrar() {
        scanner.close();
    }
}