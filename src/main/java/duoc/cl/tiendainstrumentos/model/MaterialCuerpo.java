package duoc.cl.tiendainstrumentos.model;

public enum MaterialCuerpo {
    MADERA(1, "Madera"),
    METAL(2, "Metal"),
    PLASTICO(3, "Plastico"),
    PLATA(4, "Plata");

    private int idMaterialCuerpo;
    private String nombreMaterialCuerpo;

    MaterialCuerpo(int idMaterialCuerpo, String nombreMaterialCuerpo) {
        this.idMaterialCuerpo = idMaterialCuerpo;
        this.nombreMaterialCuerpo = nombreMaterialCuerpo;
    }

    public int getIdMaterialCuerpo() {
        return idMaterialCuerpo;
    }

    public static MaterialCuerpo fromId(int id) {
        for (MaterialCuerpo mc : values()) {
            if (mc.idMaterialCuerpo == id) {
                return mc;
            }
        }
        throw new IllegalArgumentException("ID de material del cuerpo inválido: " + id);
    }

    @Override
    public String toString() {
        return nombreMaterialCuerpo;
    }
}
