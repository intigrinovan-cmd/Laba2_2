package com.example.laba2_2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;

public class HelloApplication extends Application {
    static final int CANVAS_SIZE = 650;
    static final int SCENE_SIZE = 700;

    @Override
    public void start(Stage stage) throws Exception {

        VBox startvbox = new VBox();
        Button open_button = new Button("Открыть");
        Canvas start_canvas = new Canvas(CANVAS_SIZE ,CANVAS_SIZE);

        open_button.setOnAction(event -> {
            try {
                playGame(stage);
            } catch (Exception e) {
                System.err.println("Ошибка при открытии файла: " + e.getMessage());
            }
        });

        startvbox.getChildren().add(start_canvas);
        startvbox.getChildren().add(open_button);
        startvbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(startvbox, SCENE_SIZE, SCENE_SIZE);
        stage.setTitle("laba2");
        stage.setScene(scene);
        stage.show();


    }
    private void playGame(Stage stage){
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            CrosswordsLoader loader = new CrosswordsLoader();
            int[][] result = loader.loadFromFile(file.getAbsolutePath());
            int cell_count = result.length;
            Canvas canvas = new Canvas(CANVAS_SIZE ,CANVAS_SIZE);
            VBox vbox = new VBox();
            Button button = new Button("Закрыть");
            button.setOnAction(event2 -> {
                stage.close();
            });
            vbox.getChildren().add(canvas);
            vbox.getChildren().add(button);
            vbox.setAlignment(Pos.CENTER);
            Scene scene2 = new Scene(vbox, SCENE_SIZE, SCENE_SIZE);
            Graphics graphics = new Graphics(canvas, cell_count);
            Controller controller = new Controller(graphics, result, cell_count);
            stage.setScene(scene2);
            stage.show();
        }
    }
}