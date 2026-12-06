package duoc.cl.tiendainstrumentos.model;

public enum TipoMadera {
    CAOBA(1, "Caoba"),
    ARCE(2, "Arce"),
    ABETO(3, "Abeto"),
    PALO_ROSA(4, "Palo de rosa");

    private int idTipoMadera;
    private String nombreTipoMadera;

    TipoMadera(int idTipoMadera, String nombreTipoMadera) {
        this.idTipoMadera = idTipoMadera;
        this.nombreTipoMadera = nombreTipoMadera;
    }

    public int getIdTipoMadera() {
        return idTipoMadera;
    }

    public static TipoMadera fromId(int id) {
        for (TipoMadera tm : values()) {
            if (tm.idTipoMadera == id) {
                return tm;
            }
        }
        throw new IllegalArgumentException("ID de tipo de madera inválido: " + id);
    }

    @Override
    public String toString() {
        return nombreTipoMadera;
    }
}
