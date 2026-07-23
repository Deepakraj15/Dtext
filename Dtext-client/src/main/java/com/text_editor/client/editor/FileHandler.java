package com.text_editor.client.editor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileHandler {

    /**
     * Open file if it exists 
     * Create the file if it doesn't exist
     * 
     * @param filePath
     * @return
     * @throws IOException
     */
    public Path openFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            Files.createFile(path);
        }

        return path;
    }
    
    /**
     * Reads and return a string of the original file.
     * 
     * @param path
     * @return String representation of the file content
     * @throws IOException
     */
    public String readFile(Path path) throws IOException {
       return Files.readString(path);
    }
}
