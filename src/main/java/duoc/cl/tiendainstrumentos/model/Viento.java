package duoc.cl.tiendainstrumentos.model;

public class Viento extends Instrumento {
    private MaterialCuerpo materialCuerpo;
    private Afinacion afinacion;
    private boolean incluyeBoquilla;

    public Viento() {
    }

    public Viento(String codigo, String descripcion, Marca marca, String modelo, double precio, int stock, EstadoInstrumento estado, MaterialCuerpo materialCuerpo, Afinacion afinacion, boolean incluyeBoquilla) {
        super(codigo, descripcion, marca, modelo, precio, stock, estado);
        this.materialCuerpo = materialCuerpo;
        this.afinacion = afinacion;
        this.incluyeBoquilla = incluyeBoquilla;
    }

    public MaterialCuerpo getMaterialCuerpo() {
        return materialCuerpo;
    }
    public void setMaterialCuerpo(MaterialCuerpo materialCuerpo) {
        this.materialCuerpo = materialCuerpo;
    }

    public Afinacion getAfinacion() {
        return afinacion;
    }
    public void setAfinacion(Afinacion afinacion) {
        this.afinacion = afinacion;
    }

    public boolean isIncluyeBoquilla() {
        return incluyeBoquilla;
    }
    public void setIncluyeBoquilla(boolean incluyeBoquilla) {
        this.incluyeBoquilla = incluyeBoquilla;
    }

    @Override
    public double calcularCostoMantencion() {
        if (this.materialCuerpo == MaterialCuerpo.MADERA) {
            return 20000 + 5000;
        } else {
            return 20000;
        }
    }

    @Override
    public String getRutaIcono(){
        return "/duoc/cl/tiendainstrumentos/icons/viento.png";
    }
}
