package com.example.laba2_2;

import java.io.*;
import java.util.*;

public class CrosswordsLoader {
    public int[][] loadFromFile(String fileName) {
        BufferedReader buf = null;
        try {
            buf = new BufferedReader(new FileReader(fileName));
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = buf.readLine()) != null) {
                lines.add(line.trim());
            }

            int rows = lines.size();
            int cols = lines.get(0).length();

            int[][] result = new int[rows][cols];

            for (int i = 0; i < rows; i++) {
                String currentRow = lines.get(i);
                for (int j = 0; j < cols; j++) {
                    result[i][j] = Integer.parseInt(currentRow.substring(j, j+1));
                }
            }
            return result;
        } catch (IOException | NumberFormatException ex) {
            throw new RuntimeException("Ошибка при чтении файла '" + fileName + ": " + ex.getMessage(), ex);
        } finally {
            if (buf != null) {
                try {
                    buf.close();
                } catch (IOException ignored) {}
            }
        }
    }
}

