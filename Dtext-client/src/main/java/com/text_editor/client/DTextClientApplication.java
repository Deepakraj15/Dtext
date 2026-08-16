package com.text_editor.client;

import com.text_editor.client.editor.connection.ConnectionHandler;
import com.text_editor.client.terminal.DTextTerminal;

public class DTextClientApplication {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java -jar text-editor.jar <file-path>");
            return;
        }

        try {
            DTextTerminal editor = new DTextTerminal();
            ConnectionHandler connectionHandler = new ConnectionHandler();
            connectionHandler.openConn();
            editor.openFile(args[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}