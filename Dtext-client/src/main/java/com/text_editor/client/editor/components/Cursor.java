package com.text_editor.client.editor.components;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Cursor {

    private int row;
    private int column;

    public Cursor() {
        this(0, 0);
    }

    public void setPosition(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public void moveLeft() {
        if (column > 0) {
            column--;
        }
    }

    public void moveRight() {
        column++;
    }

    public void moveUp() {
        if (row > 0) {
            row--;
        }
    }

    public void moveDown() {
        row++;
    }
}