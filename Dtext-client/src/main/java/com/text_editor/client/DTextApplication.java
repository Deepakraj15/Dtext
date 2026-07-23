package com.text_editor.client;

import com.text_editor.client.terminal.DTextTerminal;

public class DTextApplication {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java -jar text-editor.jar <file-path>");
            return;
        }

        try {
            DTextTerminal editor = new DTextTerminal();
            editor.openFile(args[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}