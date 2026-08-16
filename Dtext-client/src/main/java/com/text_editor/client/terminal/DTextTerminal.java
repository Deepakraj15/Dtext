package com.text_editor.client.terminal;

import java.io.IOException;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.text_editor.client.editor.Editor;
import com.text_editor.client.editor.FileHandler;

public class DTextTerminal {

    private Screen screen;

    public void openFile(String fileName) throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        Terminal terminal = terminalFactory.createTerminal();

        screen = new TerminalScreen(terminal);

        try {
            FileHandler fileHandler = new FileHandler();
            Editor editor = new Editor(screen, fileHandler, fileName);

            screen.startScreen();

            editor.start();
        } finally {
            screen.stopScreen();
        }
    }

}