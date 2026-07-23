package com.text_editor.client.editor.theme;

import java.util.HashMap;
import java.util.Map;

import lombok.Getter;

@Getter
class Color {
    private final int r;
    private final int g;
    private final int b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }
}

public class ColorRegistry {

    private final Map<String, Color> colorCache = new HashMap<>();

    public Color getColor(String username) {
        return colorCache.computeIfAbsent(username, this::generateColor);
    }

    private Color generateColor(String username) {
        int hash = username.hashCode();

        int r = (hash >> 16) & 0xFF;
        int g = (hash >> 8) & 0xFF;
        int b = hash & 0xFF;

        return new Color(r, g, b);
    }
}