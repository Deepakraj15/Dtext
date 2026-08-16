package com.text_editor.client.editor;

import com.googlecode.lanterna.TerminalSize;
import com.text_editor.client.editor.components.Cursor;
import com.text_editor.common.core.Piece;
import com.text_editor.common.core.PieceTable;

import lombok.Getter;

@Getter
public class ViewPort {

    // First and last visible document rows
    private int startRow;
    private int endRow;

    // Terminal dimensions
    private int terminalWidth;
    private int terminalHeight;

    // Default height of the action bar
    private int ACTION_BAR_HEIGHT = 1;

    // Line number panel
    private int LINE_NUMBER_WIDTH = 4;

    // Separator between line number and document
    private int SEPARATOR_WIDTH = 1;

    public ViewPort(TerminalSize size) {
        this.startRow = 0;
        updateSize(size);
    }

    public ViewPort(int startRow, int endRow) {
        this.startRow = startRow;
        this.endRow = endRow;
    }

    public void updateSize(TerminalSize size) {

        this.terminalWidth = size.getColumns();
        this.terminalHeight = size.getRows();

        // Last row is reserved for action bar
        int documentHeight = terminalHeight - ACTION_BAR_HEIGHT;

        this.endRow = startRow + documentHeight - ACTION_BAR_HEIGHT;
    }

    /**
     * Returns only the text belonging to the visible rows.
     *
     * startRow and endRow are document row numbers.
     */
    public String getCurrentView(PieceTable pieceTable) {

        StringBuilder currentView = new StringBuilder();

        int currentRow = 0;

        for (Piece piece : pieceTable.getPieces()) {

            /*
             * Read the piece in chunks instead of reading
             * one character at a time.
             */
            String pieceText = pieceTable.read(
                    piece,
                    0,
                    piece.getLength());

            int lineStart = 0;

            for (int i = 0; i < pieceText.length(); i++) {

                if (pieceText.charAt(i) == '\n') {

                    if (currentRow >= startRow &&
                            currentRow <= endRow) {

                        currentView.append(
                                pieceText,
                                lineStart,
                                i + 1);
                    }

                    currentRow++;

                    /*
                     * We are past the viewport.
                     */
                    if (currentRow > endRow) {
                        return currentView.toString();
                    }

                    lineStart = i + 1;
                }
            }

            /*
             * Handle text after the final newline
             * in this piece.
             */
            if (lineStart < pieceText.length() &&
                    currentRow >= startRow &&
                    currentRow <= endRow) {

                currentView.append(
                        pieceText,
                        lineStart,
                        pieceText.length());
            }
        }

        return currentView.toString();
    }

    /**
     * Width available for actual document text.
     */
    public int getDocumentWidth() {
        return terminalWidth
                - LINE_NUMBER_WIDTH
                - SEPARATOR_WIDTH;
    }

    /**
     * Column at which document text begins.
     */
    public int getDocumentStartColumn() {
        return LINE_NUMBER_WIDTH + SEPARATOR_WIDTH;
    }

    public int getLineNumberWidth() {
        return LINE_NUMBER_WIDTH;
    }

    public int getSeparatorWidth() {
        return SEPARATOR_WIDTH;
    }

    public int getStartRow() {
        return startRow;
    }

    public int getEndRow() {
        return endRow;
    }

    public void ensureCursorVisible(Cursor cursor) {

        int cursorRow = cursor.getRow();

        /*
         * Cursor is below the viewport
         */
        if (cursorRow > endRow) {

            int visibleRows = terminalHeight - 2;

            startRow = cursorRow - visibleRows + 1;

            endRow = startRow + visibleRows - 1;
        }

        /*
         * Cursor is above the viewport
         */
        else if (cursorRow < startRow) {

            startRow = cursorRow;

            int visibleRows = terminalHeight - 2;

            endRow = startRow + visibleRows - 1;
        }
    }

    public void setActionBarHeight(int height, TerminalSize size){
        this.ACTION_BAR_HEIGHT = height;
        updateSize(size);
    }

    public int getActionBarHeight(){
        return this.ACTION_BAR_HEIGHT;
    }

}