/**
 * Clase Principal - Driver Program
 * Punto de entrada de la aplicación
 * Inicializa el patrón MVC y arranca el sistema
 * 
 * NOTA: Esta es la ÚNICA clase además de VistaConsola que puede usar System.out.println
 * según las reglas de puntos DOWN
 * 
 * @author Tu Nombre
 * @version 1.0
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo y Procesos
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Simulador de procesos");

        SistemaOperativo sistema = new SistemaOperativo();
        VistaConsola vista = new VistaConsola();
        ControladorProcesos controlador = new ControladorProcesos(sistema, vista);
        controlador.iniciar();
    }
}