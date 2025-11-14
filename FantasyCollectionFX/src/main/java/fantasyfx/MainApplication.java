package fantasyfx;

import fantasyfx.model.Item;
import fantasyfx.utils.FileUtils;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/gva/psp/fantasycollectionfx/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 620, 440);
        stage.setTitle("FinalFantasy");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> {
            List<Item> items = MainController.getItems();
            FileUtils.saveItems(items);
       });
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}