package duoc.cl.tiendainstrumentos.model;

public class Cuerda extends Instrumento implements Descontable{
    private int cantidadCuerdas;
    private boolean esElectrico;
    private String tipoMadera;

    public Cuerda() {
    }

    public Cuerda(String codigo, String descripcion, Marca marca, String modelo, double precio, int stock, int cantidadCuerdas, boolean esElectrico, String tipoMadera) {
        super(codigo, descripcion, marca, modelo, precio, stock);
        this.cantidadCuerdas = cantidadCuerdas;
        this.esElectrico = esElectrico;
        this.tipoMadera = tipoMadera;
    }

    public int getCantidadCuerdas() {
        return cantidadCuerdas;
    }
    public void setCantidadCuerdas(int cantidadCuerdas) {
        this.cantidadCuerdas = cantidadCuerdas;
    }

    public boolean isEsElectrico() {
        return esElectrico;
    }
    public void setEsElectrico(boolean esElectrico) {
        this.esElectrico = esElectrico;
    }

    public String getTipoMadera() {
        return tipoMadera;
    }
    public void setTipoMadera(String tipoMadera) {
        this.tipoMadera = tipoMadera;
    }

    @Override
    public double calcularCostoMantencion() {
        if (esElectrico) {
            return 15000 + this.cantidadCuerdas * 1700;
        } else {
            return 15000 + this.cantidadCuerdas * 1100;
        }
    }

    @Override
    public boolean aplicaPromocion() {
        return this.esElectrico;
    }

    @Override
    public double calcularPrecioConDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 50) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 50");
        }

        if (!aplicaPromocion()) {
            return this.getPrecio();
        }

        return this.getPrecio() - (this.getPrecio() * (porcentaje / 100));
    }
}
