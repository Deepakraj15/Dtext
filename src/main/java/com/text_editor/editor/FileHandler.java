package com.text_editor.editor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileHandler {

    public Path openFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            Files.createFile(path);
        }

        return path;
    }
        
    public List<String> readFile(Path path) throws IOException {
        // Read file
        List<String> lines = Files.readAllLines(path);
        if (lines.isEmpty()) {
            lines.add("");
        }

        return lines;
    }
}
