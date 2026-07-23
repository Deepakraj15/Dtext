package com.text_editor.client.editor.connection;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ConnectionHanlder {
    
    public void openConn() throws IOException{
        ServerSocket server = new ServerSocket(0, 0, null);
    }
}
