package duoc.cl.tiendainstrumentos.model;

public enum EstadoInstrumento {
    DISPONIBLE(1, "Disponible"),
    EN_MANTENCION(2, "En mantención"),
    VENDIDO(3, "Vendido");

    private int idEstado;
    private String nombreEstado;

    EstadoInstrumento(int idEstado, String nombreEstado) {
        this.idEstado = idEstado;
        this.nombreEstado = nombreEstado;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public static EstadoInstrumento fromId(int id) {
        for (EstadoInstrumento ei : values()) {
            if (ei.idEstado == id) {
                return ei;
            }
        }
        throw new IllegalArgumentException("ID de estado inválido: " + id);
    }

    @Override
    public String toString() {
        return nombreEstado;
    }
}

