package fantasyfx.utils;

import javafx.scene.control.Alert;

public class MessageUtils {

    //Métoodo para mostrar un error
    public static void showError(String header, String message){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.show();
    }
    //Método para mostrar un mensaje informativo
    public static void showMessage(String header, String message){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.show();
    }
}
