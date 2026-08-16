package com.text_editor.client.editor;

import java.io.IOException;
import java.nio.file.Path;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.text_editor.client.editor.components.Cursor;
import com.text_editor.common.core.PieceTable;

public class Editor {

    private Screen screen;
    private FileHandler fileHandler;
    private String fileName;

    private Controls controls;
    private ViewPort viewPort;
    private Cursor cursor;

    private PieceTable pieceTable;

    private TerminalSize previousSize;

    private static final int HELP_MENU_BAR_HEIGHT = 3;
    /**
     * ACTION_MODE_CODE reference
     * 
     * code = 0 - default / help mode
     * code = 1 - action mode
     * 
     */
    public int ACTION_MODE_CODE = 0;

    public Editor(Screen screen, FileHandler fileHandler, String fileName) {

        this.screen = screen;
        this.fileHandler = fileHandler;
        this.fileName = fileName;

        previousSize = screen.getTerminalSize();
    }

    public void start() throws IOException {

        Path filePath = fileHandler.openFile(fileName);

        String originalContent = fileHandler.readFile(filePath);

        /*
         * Document model
         */
        pieceTable = new PieceTable(originalContent);

        /*
         * Viewport
         */
        viewPort = new ViewPort(screen.getTerminalSize());

        /*
         * Cursor
         */
        cursor = new Cursor();

        /*
         * Controls
         */
        controls = new Controls(screen, cursor, pieceTable, viewPort, this);

        /*
         * Initial render
         */
        render();

        /*
         * Keyboard loop
         */
        eventLoop();
    }

    public void render() throws IOException {

        TerminalSize size = screen.getTerminalSize();

        viewPort.updateSize(size);
        viewPort.ensureCursorVisible(cursor);

        screen.clear(); // clear old data from the screen

        TextGraphics graphics = screen.newTextGraphics();

        String content = viewPort.getCurrentView(pieceTable);

        String[] lines = content.split("\n", -1);

        int documentHeight = size.getRows() - 1;

        for (int row = 0; row < documentHeight && row < lines.length; row++) {

            int lineNumber = viewPort.getStartRow() + row + 1;

            /*
             * Line number
             */
            graphics.setForegroundColor(TextColor.ANSI.WHITE);

            graphics.setBackgroundColor(TextColor.ANSI.BLACK);

            graphics.putString(0, row, String.format("%" + viewPort.getLineNumberWidth() + "d", lineNumber));

            /*
             * Document
             */
            graphics.setForegroundColor(TextColor.ANSI.BLACK);

            graphics.setBackgroundColor(TextColor.ANSI.WHITE);

            graphics.putString(viewPort.getDocumentStartColumn(), row, lines[row]);
        }

        /*
         * ACtoin bar
         */

        graphics.setForegroundColor(TextColor.ANSI.MAGENTA_BRIGHT);
        graphics.setBackgroundColor(TextColor.ANSI.BLACK);

        String actionText = "";
        if (ACTION_MODE_CODE == 0) {
           actionText = "Press ESC to open \"Control Menu\"";
        } else {
            actionText = "Press Commands \t s to save \t c to close \t Esc to move to help mode";
        }
         graphics.putString(0, size.getRows() - viewPort.getACTION_BAR_HEIGHT(), actionText);
        /*
         * Cursor
         */
        int cursorX = viewPort.getDocumentStartColumn() + cursor.getColumn();

        int cursorY = cursor.getRow() - viewPort.getStartRow();

        if (cursorY >= 0 && cursorY < documentHeight && cursorX >= viewPort.getDocumentStartColumn()
                && cursorX < size.getColumns()) {

            screen.setCursorPosition(new TerminalPosition(cursorX, cursorY));
        }

        screen.refresh();
    }

    private boolean terminalResized() {

        TerminalSize currentSize = screen.getTerminalSize();

        if (!currentSize.equals(previousSize)) {

            previousSize = currentSize;

            return true;
        }

        return false;
    }

    public void eventLoop() throws IOException {

        while (true) {

            /*
             * Check resize before waiting
             * for keyboard input.
             */
            if (terminalResized()) {
                render();
            }

            KeyStroke keyStroke = screen.readInput();

            if (keyStroke == null) {
                continue;
            }

            boolean running = controls.handleKey(keyStroke);

            if (!running) {
                break;
            }

            /*
             * Re-render after every change/key.
             */
            render();
        }
    }

    public void openControlPanel() {
        try {
            TerminalSize size = screen.getTerminalSize();
            viewPort.setActionBarHeight(HELP_MENU_BAR_HEIGHT, size);
            this.ACTION_MODE_CODE = 1; // to switch to action mode.
            render();
        } catch (IOException e) {
            System.out.print("Failed to switch to action mode");
        }
    }

    public void closeControlPanel(){
         try {
            TerminalSize size = screen.getTerminalSize();
            viewPort.setActionBarHeight(1, size);
            this.ACTION_MODE_CODE = 0; // to switch to action mode.
            render();
        } catch (IOException e) {
            System.out.print("Failed to switch to action mode");
        }
    }
}