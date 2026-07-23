package com.text_editor.common.core;

import java.util.ArrayList;
import java.util.List;

public class PieceTable {

    public String originalBuffer;
    public StringBuilder addBuffer;
    public List<Piece> pieces;

    /**
     * to initialize piece table with read-only buffer
     * original buffer.
     */
    public PieceTable(String text) {

        originalBuffer = text;

        addBuffer = new StringBuilder();

        pieces = new ArrayList<>();

        pieces.add(
                new Piece(
                        PieceType.ORIGINAL,
                        0,
                        text.length()));
    }

    public String getText() {
        StringBuilder sb = new StringBuilder();

        for (Piece piece : pieces) {
            if (piece.getBufferType() == PieceType.ORIGINAL) {
                sb.append(originalBuffer,
                        piece.getStart(),
                        piece.getStart() + piece.getLength());
            } else {
                sb.append(addBuffer,
                        piece.getStart(),
                        piece.getStart() + piece.getLength());
            }
        }

        return sb.toString();
    }
}
