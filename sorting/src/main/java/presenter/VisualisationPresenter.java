package presenter;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import sorts.Sorter;
import util.SorterRunner;
import util.ArrayObserver;
import util.SwapList;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VisualisationPresenter implements ArrayObserver {

    private static final int BAR_WIDTH = 10;
    private static final int OFFSET = 5;


    @FXML
    Label accessCountLabel;

    @FXML
    Canvas canvas;
    @FXML
    Label progressLabel;
    @FXML
    Label compCountLabel;

    private GraphicsContext gc;

    private SwapList<Integer> list;
    private Sorter sorter;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private Future<?> sortingTask;

    @FXML
    private void initialize() {
        this.gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLUE);
        canvas.widthProperty().bind(((BorderPane) canvas.getParent()).widthProperty());
        canvas.heightProperty().bind(((BorderPane) canvas.getParent()).heightProperty());

        canvas.widthProperty().addListener((obs, oldVal, newVal) -> {
            clear();
            draw();
        });
        canvas.heightProperty().addListener((obs, oldVal, newVal) ->
        {
            clear();
            draw();
        });
    }


    public void setSorter(Sorter sorter) {
        this.sorter = sorter;
    }

    public void setList(SwapList<Integer> list) {
        this.list = list;
    }


    public void run() {
        list.addObserver(this);
        SorterRunner sorterRunner = new SorterRunner(sorter, list);
        draw();
        sortingTask = executor.submit(() -> {
            sorterRunner.run();
            Platform.runLater(() -> progressLabel.setText("Done!"));
            list.removeObserver(this);
        });
    }

    public void stopSorting() {
        if (sortingTask != null) {
            sortingTask.cancel(true);
        }
        executor.shutdownNow();
    }

    @Override
    public void update() {
        //Platform.runLater(this::draw);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        clear();
        draw();
        updateLabels();
    }

    private void clear() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    private void draw() {
        //according to the list's size, need to determine
        // the width of each bar (one width)
        // the position of each bar
        // first pos. is zero
        // second is distance between + width

        double barWidth = (canvas.getWidth() - OFFSET * (list.size() + 1)) / (list.size());
        double barHeight = canvas.getHeight() * 0.9 / (list.size());

        double[] pos = new double[list.size()];
        double[] heights = new double[list.size()];
        for (int i = 0; i < list.size(); i++) {
            pos[i] = OFFSET * (i + 1) + barWidth * i;
            heights[i] = barHeight * (list.silentGet(i));
        }

        for (int i = 0; i < list.size(); i++) {
            gc.fillRect(pos[i], canvas.getHeight() - heights[i] - 2 * OFFSET, barWidth, heights[i]);

        }
    }

    private void updateLabels(){
        Platform.runLater(() -> accessCountLabel.setText("    Array accesses: %d".formatted(list.getAccessCount())));
        Platform.runLater(() -> compCountLabel.setText("    Number of comparisons: %d".formatted(sorter.getComparisons())));
    }
}
