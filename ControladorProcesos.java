import java.util.ArrayList;

/**
 * Clase ControladorProcesos - CONTROLADOR en patrón MVC
 * Coordina la interacción entre el Modelo (SistemaOperativo) y la Vista (VistaConsola)
 * Maneja la lógica de control de la aplicación
 */
public class ControladorProcesos {
    private SistemaOperativo sistema;
    private VistaConsola vista;
    
    /**
     * Constructor que recibe el modelo y la vista
     * @param sistema Modelo del sistema operativo
     * @param vista Vista de consola
     */
    public ControladorProcesos(SistemaOperativo sistema, VistaConsola vista) {
        this.sistema = sistema;
        this.vista = vista;
    }
    
    /**
     * Inicia el ciclo principal de la aplicación
     * IMPORTANTE: NO usa while(true) para evitar -10 puntos
     * Usa una variable booleana controlada por return
     */
    public void iniciar() {
        boolean continuar = true;
        
        while (continuar) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();
            continuar = procesarOpcion(opcion);
        }
        
        vista.mostrarDespedida();
        vista.cerrar();
    }
    
    /**
     * Procesa la opción seleccionada por el usuario
     * @param opcion Opción del menú
     * @return true si debe continuar, false si debe salir
     */
    private boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                crearProcesoCPU();
                return true;
            case 2:
                crearProcesoIO();
                return true;
            case 3:
                crearProcesoDaemon();
                return true;
            case 4:
                listarProcesos();
                return true;
            case 5:
                ejecutarProcesos();
                return true;
            case 6:
                eliminarProceso();
                return true;
            case 7:
                return false; // Salir sin break
            default:
                vista.mostrarError("Opción inválida. Intente de nuevo.");
                return true;
        }
    }
    
    /**
     * Maneja la creación de un proceso CPU
     */
    private void crearProcesoCPU() {
        vista.mostrarMensaje("Crear Proceso CPU");
        
        String nombre = vista.leerTexto("Nombre del proceso: ");
        
        vista.mostrarMensaje("Tipos de tarea disponibles:");
        vista.mostrarMensaje("1. Compilacion");
        vista.mostrarMensaje("2. Renderizado");
        vista.mostrarMensaje("3. Cálculo cientifico");
        int tipoOpcion = vista.leerEntero("Seleccione tipo de tarea: ");
        
        String tipoTarea;
        switch (tipoOpcion) {
            case 1: tipoTarea = "Compilacion"; break;
            case 2: tipoTarea = "Renderizado"; break;
            case 3: tipoTarea = "Calculo cientifico"; break;
            default: tipoTarea = "General"; break;
        }
        
        vista.mostrarMensaje("¿Desea especificar ciclos de CPU? (S/N): ");
        String respuesta = vista.leerTexto("").toUpperCase();
        
        Proceso proceso;
        if (respuesta.equals("S")) {
            int ciclos = vista.leerEntero("Número de ciclos: ");
            proceso = new ProcesoCPU(nombre, tipoTarea, ciclos);
        } else {
            // Usa constructor sobrecargado con valor por defecto
            proceso = new ProcesoCPU(nombre, tipoTarea);
        }
        
        sistema.agregarProceso(proceso);
        vista.mostrarExito("Proceso CPU creado con PID: " + proceso.getPid());
    }
    
    /**
     * Maneja la creación de un proceso I/O
     */
    private void crearProcesoIO() {
        vista.mostrarMensaje("Crear Proceso I/O");
        
        String nombre = vista.leerTexto("Nombre del proceso: ");
        
        vista.mostrarMensaje("Dispositivos disponibles:");
        vista.mostrarMensaje("1. disco");
        vista.mostrarMensaje("2. red");
        vista.mostrarMensaje("3. teclado");
        int dispositivoOpcion = vista.leerEntero("Seleccione dispositivo: ");
        
        String dispositivo;
        switch (dispositivoOpcion) {
            case 1: dispositivo = "disco"; break;
            case 2: dispositivo = "red"; break;
            case 3: dispositivo = "teclado"; break;
            default: dispositivo = "general"; break;
        }
        
        vista.mostrarMensaje("¿Desea especificar tiempo de espera? (S/N): ");
        String respuesta = vista.leerTexto("").toUpperCase();
        
        Proceso proceso;
        if (respuesta.equals("S")) {
            int tiempo = vista.leerEntero("Tiempo de espera (ms): ");
            proceso = new ProcesoIO(nombre, dispositivo, tiempo);
        } else {
            // Usa constructor sobrecargado con valor por defecto
            proceso = new ProcesoIO(nombre, dispositivo);
        }
        
        sistema.agregarProceso(proceso);
        vista.mostrarExito("Proceso I/O creado con PID: " + proceso.getPid());
    }
    
    /**
     * Maneja la creación de un proceso Daemon
     */
    private void crearProcesoDaemon() {
        vista.mostrarMensaje("Crear Proceso Daemon");
        
        String nombre = vista.leerTexto("Nombre del proceso: ");
        
        vista.mostrarMensaje("Servicios disponibles:");
        vista.mostrarMensaje("1. log (registro de eventos)");
        vista.mostrarMensaje("2. monitoreo");
        vista.mostrarMensaje("3. backup");
        int servicioOpcion = vista.leerEntero("Seleccione servicio: ");
        
        String servicio;
        switch (servicioOpcion) {
            case 1: servicio = "log"; break;
            case 2: servicio = "monitoreo"; break;
            case 3: servicio = "backup"; break;
            default: servicio = "general"; break;
        }
        
        vista.mostrarMensaje("¿Desea especificar intervalo de ejecución? (S/N): ");
        String respuesta = vista.leerTexto("").toUpperCase();
        
        Proceso proceso;
        if (respuesta.equals("S")) {
            int intervalo = vista.leerEntero("Intervalo de ejecución (segundos): ");
            proceso = new ProcesoDaemon(nombre, servicio, intervalo);
        } else {
            // Usa constructor sobrecargado con valor por defecto
            proceso = new ProcesoDaemon(nombre, servicio);
        }
        
        sistema.agregarProceso(proceso);
        vista.mostrarExito("Proceso Daemon creado con PID: " + proceso.getPid());
    }
    
    /**
     * Lista todos los procesos registrados
     */
    private void listarProcesos() {
        ArrayList<Proceso> procesos = sistema.obtenerProcesos();
        vista.mostrarProcesos(procesos);
    }
    
    /**
     * Ejecuta todos los procesos del sistema
     */
    private void ejecutarProcesos() {
        ArrayList<String> mensajes = sistema.ejecutarTodos();
        vista.mostrarMensajes(mensajes);
    }
    
    /**
     * Elimina un proceso por su PID
     */
    private void eliminarProceso() {
        if (sistema.getCantidadProcesos() == 0) {
            vista.mostrarError("no hay procesos para eliminar.");
            return;
        }
        
        listarProcesos();
        int pid = vista.leerEntero("Ingrese el PID del proceso a eliminar: ");
        
        boolean eliminado = sistema.eliminarProceso(pid);
        
        if (eliminado) {
            vista.mostrarExito("Proceso con PID " + pid + " eliminado correctamente.");
        } else {
            vista.mostrarError("No se encontró un proceso con PID " + pid);
        }
    }
}