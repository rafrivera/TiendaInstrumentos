package duoc.cl.tiendainstrumentos.model;

public class Percusion extends Instrumento implements Descontable{
    private boolean esAfinable;
    private MaterialParche materialParche;
    private boolean incluyeBaquetas;

    public Percusion() {
    }

    public Percusion(String codigo, String descripcion, Marca marca, String modelo, double precio, int stock, EstadoInstrumento estado, boolean esAfinable, MaterialParche materialParche, boolean incluyeBaquetas) {
        super(codigo, descripcion, marca, modelo, precio, stock, estado);
        this.esAfinable = esAfinable;
        this.materialParche = materialParche;
        this.incluyeBaquetas = incluyeBaquetas;
    }

    public boolean isEsAfinable() {
        return esAfinable;
    }
    public void setEsAfinable(boolean esAfinable) {
        this.esAfinable = esAfinable;
    }

    public MaterialParche getMaterialParche() {
        return materialParche;
    }
    public void setMaterialParche(MaterialParche materialParche) {
        this.materialParche = materialParche;
    }

    public boolean isIncluyeBaquetas() {
        return incluyeBaquetas;
    }
    public void setIncluyeBaquetas(boolean incluyeBaquetas) {
        this.incluyeBaquetas = incluyeBaquetas;
    }

    @Override
    public double calcularCostoMantencion() {
        if (esAfinable) {
            return 8000 + 4000;
        } else {
            return 8000;
        }
    }

    @Override
    public boolean aplicaPromocion() {
        return this.incluyeBaquetas || this.getStock() >= 5;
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

    @Override
    public String getRutaIcono(){
        return "/duoc/cl/tiendainstrumentos/icons/percusion.png";
    }

}
