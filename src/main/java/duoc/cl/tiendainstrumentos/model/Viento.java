package duoc.cl.tiendainstrumentos.model;

public class Viento extends Instrumento {
    private String materialCuerpo;
    private String afinacion;
    private boolean incluyeBoquilla;

    public Viento() {
    }

    public Viento(String materialCuerpo, String afinacion, boolean incluyeBoquilla) {
        this.materialCuerpo = materialCuerpo;
        this.afinacion = afinacion;
        this.incluyeBoquilla = incluyeBoquilla;
    }

    public String getMaterialCuerpo() {
        return materialCuerpo;
    }
    public void setMaterialCuerpo(String materialCuerpo) {
        this.materialCuerpo = materialCuerpo;
    }

    public String getAfinacion() {
        return afinacion;
    }
    public void setAfinacion(String afinacion) {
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
        if (materialCuerpo.equals("Madera")) {
            return 20000 + 5000;
        } else {
            return 20000;
        }
    }
}
