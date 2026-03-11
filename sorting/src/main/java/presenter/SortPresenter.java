package presenter;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import sorts.*;
import util.RandomListGenerator;
import util.SwapList;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class SortPresenter {
    @FXML
    private ComboBox<Sorts> availableSortsBox;

    @FXML
    private Button startButton;

    @FXML
    private Spinner<Integer> sizeReader;

    @FXML
    private void initialize(){
        initialiseComboBox();
        startButton.setOnAction(event -> launchSort());
    }

    private void initialiseComboBox() {
        availableSortsBox.getItems().addAll(Sorts.getValues().stream().toList());
    }

    private void launchSort(){
        try{
        Sorter sorter = availableSortsBox.getValue().getSorter();
        //SwapList<Integer> toSort=new SwapList<>(List.of(2,1,3,7,4,8,5,6,9));
        SwapList<Integer> toSort= RandomListGenerator.create(sizeReader.getValue());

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
