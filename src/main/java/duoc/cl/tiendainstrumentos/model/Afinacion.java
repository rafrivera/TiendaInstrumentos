package duoc.cl.tiendainstrumentos.model;

public enum Afinacion {
    DO(1, "Do (C)"),
    SI_BEMOL(2, "Si bemol (Bb)"),
    MI_BEMOL(3, "Mi bemol (Eb)"),
    FA(4, "Fa (F)");

    private int idAfinacion;
    private String nombreAfinacion;

    Afinacion(int idAfinacion, String nombreAfinacion) {
        this.idAfinacion = idAfinacion;
        this.nombreAfinacion = nombreAfinacion;
    }

    public int getIdAfinacion() {
        return idAfinacion;
    }

    public static Afinacion fromId(int id) {
        for (Afinacion a : values()) {
            if (a.idAfinacion == id) {
                return a;
            }
        }
        throw new IllegalArgumentException("ID de afinación inválido: " + id);
    }

    @Override
    public String toString() {
        return nombreAfinacion;
    }

}
