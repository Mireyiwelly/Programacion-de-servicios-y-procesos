module gva.psp.fantasycollectionfx {
    requires javafx.controls;
    requires javafx.fxml;



    exports fantasyfx;
    opens fantasyfx to javafx.fxml;
    opens fantasyfx.model to javafx.base;
}