package com.example.laba2_2;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import java.util.List;

public class Graphics {
    static final int PADDING = 85;
    private final GraphicsContext gc;
    private OnClick onClick;
    private OnClick_left onClick_left;
    private final Canvas canvas;
    private final int cell_count;
    private final int cell_size;

    public Graphics(Canvas canvas, int cell_count) {
        this.gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        this.cell_count = cell_count;
        this.cell_size = (500 / cell_count);
        this.canvas = canvas;
        canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            if (onClick == null || onClick_left == null) {
                return;
            }
            int x = (int) event.getX();
            int y = (int) event.getY();

            int i = ((x - PADDING) / cell_size);
            int j = ((y - PADDING) / cell_size);

            if (event.getButton() == MouseButton.PRIMARY) {
                if (i >= 0 && i < cell_count && j >= 0 && j < cell_count) {
                    onClick.onClick(i, j);
                }
            }
            else if (event.getButton() == MouseButton.SECONDARY) {
                if (i >= 0 && i < cell_count && j >= 0 && j < cell_count) {
                    onClick_left.onClick_left(i, j);
                }
            }
        });
    }


    public void setOnClick(OnClick onClick) {
        this.onClick = onClick;
    }


    public void setOnClick_left(OnClick_left onClick_left) {
        this.onClick_left = onClick_left;
    }


    public void drawState(int[][] start_field, boolean[][] blocking) {
        for (int i = 0; i < cell_count; i++) {
            for (int j = 0; j < cell_count; j++) {
                drawCell(i, j, start_field[i][j], blocking[i][j]);
            }
        }
    }


    private void drawCell(int i, int j, int cell, boolean blocking) {
        if (blocking) {
            return;
        }
        if (cell == 0) {
            gc.setFill(Color.WHITE);
            gc.setStroke(Color.BLACK);
        } else if (cell == 1) {
            gc.setFill(Color.BLACK);
            gc.setStroke(Color.WHITE);
        }

        gc.fillRect(cell_size * i + PADDING, cell_size * j + PADDING, cell_size, cell_size);
        gc.strokeRect(cell_size * i + PADDING, cell_size * j + PADDING, cell_size, cell_size);
    }


    public void drawHints(List<List<Integer>> hints) {
        int maxHintSize = 0;
        for (List<Integer> hint : hints) {
            if (hint.size() > maxHintSize) {
                maxHintSize = hint.size();
            }
        }

        gc.save();
        gc.setFill(Color.BLACK);

        for (int i = 0; i < cell_count; i++) {
            List<Integer> hint = hints.get(i);
            for (int k = 0; k < hint.size(); k++) {
                int value = hint.get(k);
                gc.fillText(Integer.toString(value),
                        PADDING + i*cell_size + cell_size/2 - 2,
                        k*(PADDING/maxHintSize) + PADDING/5);
            }
        }

        for (int i = 0; i < cell_count; i++) {
            List<Integer> hint = hints.get(cell_count+i);
            for (int k = 0; k < hint.size(); k++) {
                int value = hint.get(k);
                gc.fillText(Integer.toString(value),
                        k*(PADDING/maxHintSize)*1.2 + PADDING/15,
                        PADDING + i*cell_size + cell_size/2 + 3);
            }
        }
        gc.restore();
    }


    public void drawWinner(){
        gc.save();
        gc.setFill(Color.RED);
        gc.setFont(Font.font( 24));
        gc.fillText("Вы победили!!!",250, 620);
        gc.restore();
    }


    interface OnClick {
        void onClick(int i, int j);
    }
    interface OnClick_left {
        void onClick_left(int i, int j);
    }

}
