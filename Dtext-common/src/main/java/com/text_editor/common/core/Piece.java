package com.text_editor.common.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Piece {
    private PieceType bufferType;
    private int start;
    private int length;
}
