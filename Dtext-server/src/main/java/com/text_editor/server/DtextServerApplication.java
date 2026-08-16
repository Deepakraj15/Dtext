package com.text_editor.server;

import com.text_editor.server.connection.Connection;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DtextServerApplication {

    public static void main(String[] args) {
        try {
            log.info("Starting the server");
            Connection conn = new Connection();
            conn.startListening();
            log.error("Server has been started");
        } catch (Exception e) {
            log.error("Error occurred while starting the server. ERROR::", e.getMessage());
        }

    }
}
