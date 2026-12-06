package duoc.cl.tiendainstrumentos.model;

public interface Descontable {
    double calcularPrecioConDescuento(double porcentaje);
    boolean aplicaPromocion();
}
