/**
 * Clase ProcesoDaemon
 * Son procesos que se ejecutan en segundo plano como servicios :D
 * Esta Hereda de Proceso
 */
public class ProcesoDaemon extends Proceso {
    private String tipoServicio;
    private int intervaloEjecucion;
    
//constructor
    public ProcesoDaemon(String nombre, String tipoServicio, int intervaloEjecucion) {
        super(nombre);
        this.tipoServicio = tipoServicio;
        this.intervaloEjecucion = intervaloEjecucion;
    }
    
//constructor sobrecargado
    public ProcesoDaemon(String nombre, String tipoServicio) {
        this(nombre, tipoServicio, 60); // Valor por defecto: 60 segundos
    }
    
//metodo ejecutar
    @Override
    public void ejecutar() {
        // Simulacion de ejecucion continua de daemon
        // Esque los daemons normalmente corren indefinidamente JAJja
    }

//metodo getTipo
    @Override
    public String getTipo() {
        return "DAEMON";
    }
    
//metodo getDetalles
    @Override
    public String getDetalles() {
        return String.format("Servicio: %s | Intervalo: %ds", tipoServicio, intervaloEjecucion);
    }
    
    // Getters específicos
    public String getTipoServicio() {
        return tipoServicio;
    }
    
    public int getIntervaloEjecucion() {
        return intervaloEjecucion;
    }
    
// Override toString to include details
    @Override
    public String toString() {
        return super.toString() + " - " + getDetalles();
    }
}
