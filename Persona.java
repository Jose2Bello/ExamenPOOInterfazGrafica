/**
 * Persona con sus datos y su historial de transacciones.
 */
public class Persona {

    String nombre;
    String cedula;
    int edad;
    String ciudad;
    String telefono;
    Transaccion[] transacciones;

    public Persona(String nombre, String cedula, int edad, String ciudad,
            String telefono, Transaccion[] transacciones) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.transacciones = transacciones;
    }
}
