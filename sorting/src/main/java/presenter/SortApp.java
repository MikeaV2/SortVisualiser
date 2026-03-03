package presenter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class SortApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("sortmenu.fxml"));
        BorderPane rootNode = loader.load();

        SortPresenter sortPresenter = loader.getController();

        stage.setTitle("Sort Visualiser");
        stage.setScene(new Scene(rootNode));

        stage.show();
    }
}
