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

    public Editor(Screen screen) {
        this.screen = screen;
    }

    public void openFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);

        // Create file if it doesn't exist
        if (!Files.exists(path)) {
            Files.createFile(path);
        }

        readFile(path);
    }

    private void readFile(Path path) throws IOException {
        // Read file
        List<String> lines = Files.readAllLines(path);
        if (lines.isEmpty()) {
            lines.add("");
        }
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
