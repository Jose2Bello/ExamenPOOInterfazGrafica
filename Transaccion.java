/**
 * Movimiento del historial. El monto negativo representa un egreso.
 */
public class Transaccion {

    String fecha;
    String descripcion;
    double monto;

    public Transaccion(String fecha, String descripcion, double monto) {
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.monto = monto;
    }
}
