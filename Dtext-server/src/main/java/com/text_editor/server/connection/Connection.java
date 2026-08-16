package com.text_editor.server.connection;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import com.text_editor.common.utils.Constants;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Connection {
    ServerSocket socket;

    public Connection() throws IOException {
        socket = new ServerSocket(Constants.SOCKET_PORT);
    }

    public void startListening() {
        while (true) {
            Socket client;
            try {
                client = socket.accept();

            } catch (IOException e) {
                log.error("Unable to accept the client connection");
            }
        }
    }
}
