package duoc.cl.tiendainstrumentos.model;

public enum MaterialParche {
    CUERO(1, "Cuero"),
    SINTETICO(2, "Sintetico"),
    KEVLAR(3, "Kevlar");

    private int idMaterialParche;
    private String nombreMaterialParche;

    MaterialParche(int idMaterialParche, String nombreMaterialParche) {
        this.idMaterialParche = idMaterialParche;
        this.nombreMaterialParche = nombreMaterialParche;
    }

    public int getIdMaterialParche() {
        return idMaterialParche;
    }

    public static MaterialParche fromId(int id) {
        for (MaterialParche mp : values()) {
            if (mp.idMaterialParche == id) {
                return mp;
            }
        }
        throw new IllegalArgumentException("ID de material del parche inválido: " + id);
    }

    @Override
    public String toString() {
        return nombreMaterialParche;
    }
}
