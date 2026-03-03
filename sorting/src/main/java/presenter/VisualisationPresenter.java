package presenter;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import sorts.Sorter;
import util.SorterRunner;
import util.ArrayObserver;
import util.SwapList;

public class VisualisationPresenter implements ArrayObserver {

    private static final int BAR_WIDTH = 10;
    private static final int OFFSET = 5;


    @FXML
    Canvas canvas;
    @FXML
    Label progressLabel;

    private GraphicsContext gc;


    private SwapList<Integer> list;
    private Sorter sorter;

    @FXML
    private void initialize() {
        this.gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLUE);
    }


    public void setSorter(Sorter sorter) {
        this.sorter = sorter;
    }

    public void setList(SwapList<Integer> list) {
        this.list = list;
    }


    public void run(){
        list.addObserver(this);
        SorterRunner sorterRunner= new SorterRunner(sorter,list);
        draw();
        Thread sortingThread = new Thread(() -> {
            sorterRunner.run();

            Platform.runLater(() -> {
                progressLabel.setText("Done!");
            });
        });

        sortingThread.start();
    }

    @Override
    public void update() {
        //Platform.runLater(this::draw);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        clear();
        draw();

    }

    private void clear(){
        gc.clearRect(0,0,canvas.getWidth(),canvas.getHeight());
    }

    private void draw(){
        for (int i = 0; i < list.size(); i++) {
            int height = list.get(i);
            gc.fillRect((i+1)*OFFSET+i*BAR_WIDTH,0,BAR_WIDTH,height*10);
        }
        IO.println(list);


    }
}
