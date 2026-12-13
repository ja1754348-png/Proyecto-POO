module com.unah {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.unah.Juegos to javafx.graphics;
    exports com.unah.Juegos;

    opens com.unah.Implementacion to javafx.graphics;
    exports com.unah.Implementacion;
}
