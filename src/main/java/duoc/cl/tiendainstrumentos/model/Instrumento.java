package duoc.cl.tiendainstrumentos.model;

public abstract class Instrumento {
    private String codigo;
    private String descripcion;
    private Marca marca;
    private String modelo;
    private double precio;
    private int stock;
    private EstadoInstrumento estado;

    public Instrumento() {
    }

    public Instrumento(String codigo, String descripcion, Marca marca, String modelo, double precio, int stock, EstadoInstrumento estado) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.stock = stock;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Marca getMarca() {
        return marca;
    }
    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public EstadoInstrumento getEstado() {
        return estado;
    }
    public void setEstado(EstadoInstrumento estado) {
        this.estado = estado;
    }

    public abstract double calcularCostoMantencion();
    public abstract String getRutaIcono();
}
