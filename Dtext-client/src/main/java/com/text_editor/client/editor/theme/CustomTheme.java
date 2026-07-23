package com.text_editor.client.editor.theme;

import com.googlecode.lanterna.TextColor;

public abstract class CustomTheme {
   
    private ColorRegistry registry;
    private String username; 

    public CustomTheme(String username){
        this.registry = new ColorRegistry();
        this.username = username;
    }

    public TextColor getThemeColor() {
        Color color = registry.getColor(username);
        return new TextColor.RGB(
                color.getR(),
                color.getG(),
                color.getB()
        );
    }
}
