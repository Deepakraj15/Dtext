package com.text_editor.client.editor.connection;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import com.text_editor.common.utils.Constants;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ConnectionHandler {
    

    public void openConn() throws IOException{
       Socket socket = new Socket("127.0.0.1", Constants.SOCKET_PORT);
      System.out.println("Connected to server");
        System.out.println(socket);

        // Streams for communication
        OutputStream out = socket.getOutputStream();
        InputStream in = socket.getInputStream();

    }
}
