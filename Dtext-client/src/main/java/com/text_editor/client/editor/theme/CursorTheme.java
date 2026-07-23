package com.text_editor.client.editor.theme;

import com.googlecode.lanterna.TextColor;

public abstract class CursorTheme implements Theme{
    private TextColor cursorTheme;
    private CustomTheme customTheme;

    public CursorTheme(CustomTheme customTheme){
       this.customTheme = customTheme;
    }

    @Override
    public TextColor getTheme(){
        return customTheme.getThemeColor();

    }
}
