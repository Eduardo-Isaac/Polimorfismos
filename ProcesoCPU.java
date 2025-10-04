/**
 * Clase ProcesoCPU
 * es procesos que realizan tareas intensivas de calculo :D
 * Hereda de Proceso 
 */
public class ProcesoCPU extends Proceso {
    private String tipoTarea;
    private int cicloCPU;
    
//constructor
    public ProcesoCPU(String nombre, String tipoTarea, int cicloCPU) {
        super(nombre);
        this.tipoTarea = tipoTarea;
        this.cicloCPU = cicloCPU;
    }
    
//constructor sobrecargado
    public ProcesoCPU(String nombre, String tipoTarea) {
        this(nombre, tipoTarea, 1000); // Valor por defecto: 1000 ciclos
    }
    
//metodo ejecutar
    @Override
    public void ejecutar() {
    }
    
//metodo getTipo
    @Override
    public String getTipo() {
        return "CPU";
    }
    
//metodo getDetalles
    @Override
    public String getDetalles() {
        return String.format("Tarea: %s | Ciclos: %d", tipoTarea, cicloCPU);
    }
    
// Getters específicos
    public String getTipoTarea() {
        return tipoTarea;
    }
    
    public int getCicloCPU() {
        return cicloCPU;
    }
    
// Override toString to include details
    @Override
    public String toString() {
        return super.toString() + " - " + getDetalles();
    }
}