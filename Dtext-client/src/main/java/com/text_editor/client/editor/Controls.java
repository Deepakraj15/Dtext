package com.text_editor.client.editor;

import java.io.IOException;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.text_editor.client.editor.components.Cursor;
import com.text_editor.common.core.PieceTable;

public class Controls {

    private final Screen screen;
    private final Cursor cursor;
    private final PieceTable pieceTable;
    private final ViewPort viewPort;
    private final Editor editor;

    public Controls(
            Screen screen,
            Cursor cursor,
            PieceTable pieceTable,
            ViewPort viewPort,
            Editor editor) {

        this.screen = screen;
        this.cursor = cursor;
        this.pieceTable = pieceTable;
        this.viewPort = viewPort;
        this.editor = editor;
    }

    protected boolean handleKey(KeyStroke keyStroke) {
        if (editor.ACTION_MODE_CODE == 1) {
            switch (keyStroke.getKeyType()) {
                case Escape:
                    editor.closeControlPanel();
                    break;
                case Character:
                    Character character = keyStroke.getCharacter();
                    if(character == 's'){
                        break;
                    } // TODO: add save logic
                    if(character == 'c'){
                        return false;
                    }
                default:
                    break;
            }

            return true;
        }
        switch (keyStroke.getKeyType()) {

            case Escape:
                editor.openControlPanel();
                break;
            case ArrowLeft:
                moveLeft();
                break;

            case ArrowRight:
                moveRight();
                break;

            case ArrowUp:
                moveUp();
                break;

            case ArrowDown:
                moveDown();
                break;

            case Backspace:
                backspace();
                break;

            case Enter:
                insert("\n");
                break;

            case Character:

                Character character = keyStroke.getCharacter();

                if (character != null) {
                    insert(character.toString());
                }

                break;

            default:
                break;
        }

        return true;
    }

    private void insert(String text) {

        int offset = pieceTable.getDocumentOffset(
                cursor.getRow(),
                cursor.getColumn());

        pieceTable.insert(offset, text);

        if (text.equals("\n")) {

            cursor.setRow(
                    cursor.getRow() + 1);

            cursor.setColumn(0);

        } else {

            cursor.setColumn(
                    cursor.getColumn() + text.length());
        }
    }

    private void backspace() {

        int row = cursor.getRow();
        int column = cursor.getColumn();

        if (row == 0 && column == 0) {
            return;
        }

        int offset = pieceTable.getDocumentOffset(
                row,
                column);

        if (offset == 0) {
            return;
        }

        pieceTable.delete(offset - 1, 1);

        if (column > 0) {

            cursor.setColumn(column - 1);

        } else {

            // We deleted the newline
            cursor.setRow(row - 1);

            String previousLine = pieceTable.getLine(
                    cursor.getRow());

            cursor.setColumn(
                    previousLine.length());
        }
    }

    private void moveLeft() {

        if (cursor.getColumn() > 0) {

            cursor.setColumn(
                    cursor.getColumn() - 1);

        } else if (cursor.getRow() > 0) {

            cursor.setRow(
                    cursor.getRow() - 1);

            String previousLine = pieceTable.getLine(
                    cursor.getRow());

            cursor.setColumn(
                    previousLine.length());
        }
    }

    private void moveRight() {

        String line = pieceTable.getLine(
                cursor.getRow());

        if (cursor.getColumn() < line.length()) {

            cursor.setColumn(
                    cursor.getColumn() + 1);

        } else if (cursor.getRow() < pieceTable.getLineCount() - 1) {

            cursor.setRow(
                    cursor.getRow() + 1);

            cursor.setColumn(0);
        }
    }

    private void moveUp() {

        if (cursor.getRow() == 0) {
            return;
        }

        int desiredColumn = cursor.getColumn();

        cursor.setRow(
                cursor.getRow() - 1);

        String line = pieceTable.getLine(
                cursor.getRow());

        cursor.setColumn(
                Math.min(
                        desiredColumn,
                        line.length()));
    }

    private void moveDown() {

        if (cursor.getRow() >= pieceTable.getLineCount() - 1) {
            return;
        }

        int desiredColumn = cursor.getColumn();

        cursor.setRow(
                cursor.getRow() + 1);

        String line = pieceTable.getLine(
                cursor.getRow());

        cursor.setColumn(
                Math.min(
                        desiredColumn,
                        line.length()));
    }
}