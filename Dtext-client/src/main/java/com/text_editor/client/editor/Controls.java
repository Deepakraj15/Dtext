package com.text_editor.client.editor;

import java.io.IOException;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class Controls {
    private Screen screen;

    public Controls(Screen screen) {
        this.screen = screen;
    }

    public void eventLoop() throws IOException {

        while (true) {

            KeyStroke keyStroke = screen.readInput();

            if (keyStroke == null) {
                continue;
            }

            if (keyStroke.getKeyType() == KeyType.Escape) {
                break;
            }

        }
    }
}
