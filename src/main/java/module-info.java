module duoc.cl.tiendainstrumentos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens duoc.cl.tiendainstrumentos to javafx.fxml;
    exports duoc.cl.tiendainstrumentos;
}