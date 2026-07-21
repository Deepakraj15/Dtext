package com.text_editor.editor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class Editor {

    private Screen screen;
    private FileHandler fileHandler;
    private String fileName; // later to be replaced with file object with meta data
    public Editor(Screen screen, FileHandler fileHandler,String fileName) {
        this.screen = screen;
        this.fileHandler = fileHandler;
        this.fileName = fileName;
    }

    public void start() throws IOException{
        Path filePath  = fileHandler.openFile(fileName);
        List<String> lines = fileHandler.readFile(filePath);
        render(lines);
    }

    private void render(List<String> lines) throws IOException {

        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();

        TerminalSize size = screen.getTerminalSize();

        // Draw file contents
        for (int row = 0; row < lines.size() && row < size.getRows() - 1; row++) {
            graphics.putString(0, row, lines.get(row));
        }

        // Status bar
        graphics.putString(
                0,
                size.getRows() - 1,
                "ESC = Quit");

        screen.refresh();
    }
}
