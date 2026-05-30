package com.example.laba2_2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Controller implements Graphics.OnClick, Graphics.OnClick_left {
    private final Graphics graphics;
    private final int[][] field;
    private final int[][] start_field;
    private final int cell_count;
    private final boolean[][] blocking;
    private boolean winner;

    public Controller(Graphics graphics, int[][] field, int cell_count) {
        this.winner = false;
        this.graphics = graphics;
        this.field = field.clone();
        this.cell_count = cell_count;
        this.start_field = new int[field.length][field[0].length];
        for(int i = 0; i < field.length; i++) {
            Arrays.fill(start_field[i], 0);
        }
        this.blocking = new boolean[cell_count][cell_count];
        graphics.setOnClick(this);
        graphics.setOnClick_left(this);
        graphics.drawState(start_field, blocking);
        List<List<Integer>> hints = calculateHints();
        graphics.drawHints(hints);
    }


    @Override
    public void onClick(int i, int j) {
        if (winner) {
            return;
        }
        if (!blocking[i][j]) {
            if (start_field[i][j] == 0) {
                start_field[i][j] = 1;
            }
            else {
                start_field[i][j] = 0;
            }
            graphics.drawState(start_field, blocking);
            checkWinner();
        }
    }


    @Override
    public void onClick_left(int i, int j) {
        if (winner) {
            return;
        }
        blocking[i][j] = !blocking[i][j];
    }


    private List<List<Integer>> calculateHints() {
        List<List<Integer>> hints = new ArrayList<>(cell_count * 2);
        for (int i = 0; i < cell_count; i++) {
            List<Integer> rowHint = new ArrayList<>();
            int count = 0;
            for (int j = 0; j < cell_count; j++) {
                if (field[i][j] == 1) {
                    count++;
                } else if (count > 0) {
                    rowHint.add(count);
                    count = 0;
                }
            }
            if (count > 0) {
                rowHint.add(count);
            }
            hints.add(rowHint);
        }

        for (int i = 0; i < cell_count; i++) {
            List<Integer> colHint = new ArrayList<>();
            int count = 0;
            for (int j = 0; j < cell_count; j++) {
                if (field[j][i] == 1) {
                    count++;
                } else if (count > 0) {
                    colHint.add(count);
                    count = 0;
                }
            }
            if (count > 0) {
                colHint.add(count);
            }
            hints.add(colHint);
        }
        return hints;
    }


    private void checkWinner() {
        for (int i = 0; i < start_field.length; i++) {
            for (int j = 0; j < start_field[i].length; j++) {
                if (start_field[i][j] != field[i][j]) {
                    return;
                }
            }
        }
        winner = true;
        graphics.drawWinner();
    }
}
