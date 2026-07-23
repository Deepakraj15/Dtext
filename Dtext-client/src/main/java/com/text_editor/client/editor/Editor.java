package com.text_editor.client.editor;

import java.io.IOException;
import java.nio.file.Path;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.text_editor.common.core.PieceTable;

public class Editor {

    private Screen screen;
    private FileHandler fileHandler;
    private String fileName; // later to be replaced with file object with meta data
    private Controls controls;

    public Editor(Screen screen, FileHandler fileHandler, String fileName) {
        this.screen = screen;
        this.fileHandler = fileHandler;
        this.fileName = fileName;
        this.controls = new Controls(screen);
    }

    public void start() throws IOException {
        Path filePath = fileHandler.openFile(fileName);
        String originalContent = fileHandler.readFile(filePath);
        PieceTable pieceTable = new PieceTable(originalContent);

        render(pieceTable);
        
        controls.eventLoop();
    }

    private void render(PieceTable pieceTable) throws IOException {

        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();

        TerminalSize size = screen.getTerminalSize();

        String[] lines = pieceTable.getText().split("\n", -1);

        for (int row = 0; row < lines.length; row++) {
            graphics.putString(0, row, lines[row]);
        }

        // Status bar
        graphics.putString(
                0,
                size.getRows() - 1,
                "ESC = Quit");

        screen.refresh();
    }
}
