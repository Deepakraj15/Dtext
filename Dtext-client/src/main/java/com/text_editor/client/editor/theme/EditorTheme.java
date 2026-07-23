package com.text_editor.client.editor.theme;

import com.googlecode.lanterna.TextColor;

import lombok.Data;

@Data
public class EditorTheme {

    private TextColor cursorColor;
    private TextColor selectionColor;
    private TextColor textColor;
    private TextColor backgroundColor;
}
