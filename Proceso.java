/**
 * Clase abstracta Proceso
    clase que sirve para diferentes procesos :D
 */
public abstract class Proceso {
//atributos protegidos para que las clases hijas puedan acceder
    protected int pid;
    protected String nombre;
    
//contador estatico para generar pids
    private static int contadorPID = 1000;
    
//constructor
    public Proceso(String nombre) {
        this.pid = contadorPID++;
        this.nombre = nombre;
    }
    
//metodos abstractos que las clases hijas deben implementar
    public abstract void ejecutar();
    
//metodo abstracto para obtener el tipo de proceso
    public abstract String getTipo();
    
//metodo abstracto para obtener detalles del proceso
    public abstract String getDetalles();
    
//getters
    public int getPid() {
        return pid;
    }
    
    public String getNombre() {
        return nombre;
    }
    
//override de toString para mostrar informacion del proceso
    @Override
    public String toString() {
        return String.format("[PID: %d] %s (%s)", pid, nombre, getTipo());
    }
    
//override de equals para comparar procesos por su pid
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Proceso proceso = (Proceso) obj;
        return pid == proceso.pid;
    }
}