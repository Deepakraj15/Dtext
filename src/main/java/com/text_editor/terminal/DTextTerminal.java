package com.text_editor.terminal;

import java.io.IOException;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.text_editor.editor.Editor;
import com.text_editor.editor.FileHandler;

public class DTextTerminal {

    private Screen screen;

    public void openFile(String fileName) throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        Terminal terminal = terminalFactory.createTerminal();

        screen = new TerminalScreen(terminal);
        FileHandler fileHandler = new FileHandler();
        Editor editor = new Editor(screen,fileHandler,fileName);
       
        screen.startScreen();

        editor.start();

        eventLoop();

        screen.stopScreen();
    }

    private void eventLoop() throws IOException {

        while (true) {

            KeyStroke keyStroke = screen.readInput();

            if (keyStroke == null) {
                continue;
            }

            if (keyStroke.getKeyType() == KeyType.Escape) {
                break;
            }

            // Print pressed key (temporary)
            System.out.println(keyStroke);
        }
    }
}