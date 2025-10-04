/**
 * Clase ProcesoIO
 * son procesos que interactúan con dispositivos de entrada y la salida :D
 * hereda de Proceso
 */
public class ProcesoIO extends Proceso {
    private String tipoDispositivo;
    private int tiempoEspera;
    
//constructor
    public ProcesoIO(String nombre, String tipoDispositivo, int tiempoEspera) {
        super(nombre);
        this.tipoDispositivo = tipoDispositivo;
        this.tiempoEspera = tiempoEspera;
    }
    
//constructor sobrecargado
    public ProcesoIO(String nombre, String tipoDispositivo) {
        this(nombre, tipoDispositivo, 500); // Valor por defecto: 500ms
    }
    
//metodo ejecutar
    @Override
    public void ejecutar() {
        // Simulación de espera de io
        try {
            Thread.sleep(tiempoEspera);
        } catch (InterruptedException e) {
            // Manejo silencioso de interrupcion
        }
    }
    
//metodo getTipo
    @Override
    public String getTipo() {
        return "I/O";
    }
    
//metodo getDetalles
    @Override
    public String getDetalles() {
        return String.format("Dispositivo: %s | Tiempo espera: %dms", tipoDispositivo, tiempoEspera);
    }
    
// getters específicos
    public String getTipoDispositivo() {
        return tipoDispositivo;
    }
    
    public int getTiempoEspera() {
        return tiempoEspera;
    }
    
// Override toString to include details
    @Override
    public String toString() {
        return super.toString() + " - " + getDetalles();
    }
}