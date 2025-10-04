import java.util.ArrayList;
/**
 * Clase SistemaOperativo
 * Gestiona la colección de procesos y la lógica de negocio
 */
public class SistemaOperativo {
//lista de procesos
    private ArrayList<Proceso> procesos;

//constructor
    public SistemaOperativo() {
        this.procesos = new ArrayList<>();
    }
    
//metodo agregarProceso
    public void agregarProceso(Proceso proceso) {
        procesos.add(proceso);
    }
    
//metodo ejecutarTodos
    public ArrayList<String> ejecutarTodos() {
        ArrayList<String> mensajes = new ArrayList<>();
        
        if (procesos.isEmpty()) {
            mensajes.add("no hay procesos para ejecutar");
            return mensajes;
        }
        
        mensajes.add("Ejecutando " + procesos.size() + " procesos");
        
        // Polimorfismo en acción no se sabe que tipo de proceso es
        for (Proceso proceso : procesos) {
            mensajes.add("Ejecutando " + proceso.toString());
            proceso.ejecutar(); 
            mensajes.add("Proceso completado");
        }
        
        mensajes.add("finalizada");
        return mensajes;
    }
    
//metodo buscarProceso
    public Proceso buscarProceso(int pid) {
        for (Proceso proceso : procesos) {
            if (proceso.getPid() == pid) {
                return proceso;
            }
        }
        return null;
    }
    
//metodo eliminarProceso
    public boolean eliminarProceso(int pid) {
        Proceso proceso = buscarProceso(pid);
        if (proceso != null) {
            procesos.remove(proceso);
            return true;
        }
        return false;
    }
    
//metodo obtenerProcesos
    public ArrayList<Proceso> obtenerProcesos() {
        return new ArrayList<>(procesos); // Retorna copia 
    }
    
//metodo getCantidadProcesos
    public int getCantidadProcesos() {
        return procesos.size();
    }
}