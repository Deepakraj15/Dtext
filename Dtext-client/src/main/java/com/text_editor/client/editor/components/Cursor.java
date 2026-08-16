package com.text_editor.client.editor.components;

import lombok.Getter;

@Getter
public class Cursor {

    private int row;
    private int column;

    public Cursor() {
        this.row = 0;
        this.column = 0;
    }

    public void moveLeft() {
        if (column > 0) {
            column--;
        }
    }

    public void moveRight(int lineLength) {
        if (column < lineLength) {
            column++;
        }
    }

    public void moveUp() {
        if (row > 0) {
            row--;
        }
    }

    public void moveDown(int totalLines) {
        if (row < totalLines - 1) {
            row++;
        }
    }

    public void setColumn(int column) {
        this.column = Math.max(0, column);
    }

    public void setRow(int row) {
        this.row = Math.max(0, row);
    }
}