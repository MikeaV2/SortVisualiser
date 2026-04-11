package presenter;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import sorts.*;
import util.ArrayType;
import util.ListGenerator;
import util.SwapList;

import java.io.IOException;

public class SortPresenter {
    @FXML
    private ComboBox<Sorts> availableSortsBox;

    @FXML
    private ComboBox<ArrayType> arrayTypesBox;

    @FXML
    private Button startButton;

    @FXML
    private Spinner<Integer> sizeReader;

    @FXML
    private void initialize(){
        initialiseComboBoxes();
        startButton.setOnAction(event -> launchSort());
    }

    private void initialiseComboBoxes() {

        availableSortsBox.getItems().addAll(Sorts.getValues());
        availableSortsBox.getSelectionModel().selectFirst();

        arrayTypesBox.getItems().addAll(ArrayType.getValues());
        arrayTypesBox.getSelectionModel().selectFirst();

    }

    private void launchSort(){
        try{
        Sorter sorter = availableSortsBox.getValue().getSorter();


        SwapList<Integer> toSort= ListGenerator.create(sizeReader.getValue(),arrayTypesBox.getValue());

        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("sortvisualiser.fxml"));
        BorderPane visRoot = loader.load();

        VisualisationPresenter visPresenter = loader.getController();
        visPresenter.setList(toSort);
        visPresenter.setSorter(sorter);

        Stage visStage = new Stage();
        visStage.setOnCloseRequest(event -> visPresenter.stopSorting());
        visStage.setTitle(availableSortsBox.getValue().toString()+" visualisation");
        visStage.setScene(new Scene(visRoot));
        visStage.show();



        Platform.runLater(visPresenter::run);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
