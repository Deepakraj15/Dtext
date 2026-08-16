package com.text_editor.common.core;

import java.util.ArrayList;
import java.util.List;

public class PieceTable {

    private final String originalBuffer;
    private final StringBuilder addBuffer;
    private final List<Piece> pieces;

    /**
     * Initializes the Piece Table with the read-only original buffer.
     */
    public PieceTable(String text) {

        this.originalBuffer = text;
        this.addBuffer = new StringBuilder();
        this.pieces = new ArrayList<>();

        if (!text.isEmpty()) {
            pieces.add(
                    new Piece(
                            PieceType.ORIGINAL,
                            0,
                            text.length()));
        }
    }

    public List<Piece> getPieces() {
        return pieces;
    }

    /**
     * Reads a portion of a piece.
     *
     * documentOffset is actually an offset INSIDE the piece.
     */
    public String read(Piece piece, int documentOffset, int length) {

        if (documentOffset < 0 ||
                length < 0 ||
                documentOffset + length > piece.getLength()) {

            throw new IndexOutOfBoundsException();
        }

        int bufferStart = piece.getStart() + documentOffset;

        if (piece.getBufferType() == PieceType.ORIGINAL) {

            return originalBuffer.substring(
                    bufferStart,
                    bufferStart + length);
        }

        return addBuffer.substring(
                bufferStart,
                bufferStart + length);
    }

    /**
     * Inserts text at a document character offset.
     */
    public void insert(int documentOffset, String text) {

        if (text == null || text.isEmpty()) {
            return;
        }

        int documentLength = getDocumentLength();

        if (documentOffset < 0 ||
                documentOffset > documentLength) {

            throw new IndexOutOfBoundsException(
                    "Invalid document offset: " + documentOffset);
        }

        /*
         * Add text to append-only buffer.
         */
        int addBufferStart = addBuffer.length();

        addBuffer.append(text);

        Piece newPiece = new Piece(
                PieceType.ADD,
                addBufferStart,
                text.length());

        /*
         * Empty document.
         */
        if (pieces.isEmpty()) {
            pieces.add(newPiece);
            return;
        }

        /*
         * Special case: inserting at the end.
         */
        if (documentOffset == documentLength) {

            /*
             * If the last piece is already an ADD piece
             * immediately before this insertion, we could
             * merge them later. For now, simply add a piece.
             */
            pieces.add(newPiece);
            return;
        }

        /*
         * Find the piece containing documentOffset.
         */
        int currentDocumentOffset = 0;

        for (int i = 0; i < pieces.size(); i++) {

            Piece piece = pieces.get(i);

            int pieceStart = currentDocumentOffset;
            int pieceEnd = pieceStart + piece.getLength();

            if (documentOffset >= pieceStart &&
                    documentOffset <= pieceEnd) {

                int offsetInsidePiece = documentOffset - pieceStart;

                /*
                 * Inserting exactly at the beginning.
                 */
                if (offsetInsidePiece == 0) {

                    pieces.add(i, newPiece);
                    return;
                }

                /*
                 * Inserting exactly at the end.
                 */
                if (offsetInsidePiece == piece.getLength()) {

                    pieces.add(i + 1, newPiece);
                    return;
                }

                /*
                 * We are inserting in the middle.
                 *
                 * Original:
                 *
                 * [ AAAAAAAAAA ]
                 *
                 * becomes:
                 *
                 * [ AAAAA ][ NEW ][ AAAAA ]
                 */

                Piece leftPiece = new Piece(
                        piece.getBufferType(),
                        piece.getStart(),
                        offsetInsidePiece);

                Piece rightPiece = new Piece(
                        piece.getBufferType(),
                        piece.getStart()
                                + offsetInsidePiece,
                        piece.getLength()
                                - offsetInsidePiece);

                /*
                 * Replace the original piece.
                 */
                pieces.set(i, leftPiece);

                pieces.add(i + 1, newPiece);
                pieces.add(i + 2, rightPiece);

                return;
            }

            currentDocumentOffset = pieceEnd;
        }
    }

    /**
     * Deletes length characters starting at documentOffset.
     */
    public void delete(int documentOffset, int length) {

        if (length <= 0) {
            return;
        }

        int documentLength = getDocumentLength();

        if (documentOffset < 0 ||
                documentOffset + length > documentLength) {

            throw new IndexOutOfBoundsException(
                    "Invalid delete range");
        }

        int deleteStart = documentOffset;
        int deleteEnd = documentOffset + length;

        int currentDocumentOffset = 0;

        for (int i = 0; i < pieces.size();) {

            Piece piece = pieces.get(i);

            int pieceStart = currentDocumentOffset;
            int pieceEnd = pieceStart + piece.getLength();

            /*
             * Piece completely before deletion.
             */
            if (pieceEnd <= deleteStart) {
                currentDocumentOffset = pieceEnd;
                i++;
                continue;
            }

            /*
             * Piece completely after deletion.
             */
            if (pieceStart >= deleteEnd) {
                break;
            }

            /*
             * Determine overlap.
             */
            int overlapStart = Math.max(deleteStart, pieceStart);

            int overlapEnd = Math.min(deleteEnd, pieceEnd);

            int removeFrom = overlapStart - pieceStart;

            int removeLength = overlapEnd - overlapStart;

            int leftLength = removeFrom;

            int rightStart = removeFrom + removeLength;

            int rightLength = piece.getLength() - rightStart;

            /*
             * Create replacement pieces.
             */
            List<Piece> replacement = new ArrayList<>();

            if (leftLength > 0) {

                replacement.add(
                        new Piece(
                                piece.getBufferType(),
                                piece.getStart(),
                                leftLength));
            }

            if (rightLength > 0) {

                replacement.add(
                        new Piece(
                                piece.getBufferType(),
                                piece.getStart() + rightStart,
                                rightLength));
            }

            /*
             * Replace the current piece.
             */
            pieces.remove(i);

            pieces.addAll(i, replacement);

            /*
             * We don't advance i because the newly inserted
             * piece may also overlap the deletion range.
             */
            currentDocumentOffset = pieceStart;

            /*
             * If deletion has finished, stop.
             */
            if (overlapEnd >= deleteEnd) {
                break;
            }
        }
    }

    /**
     * Returns the current document length.
     */
    public int getDocumentLength() {

        int length = 0;

        for (Piece piece : pieces) {
            length += piece.getLength();
        }

        return length;
    }

    /**
     * Returns the complete document.
     *
     * Useful for saving/debugging, but don't use this
     * on every render for a large document.
     */
    public String getText() {

        StringBuilder result = new StringBuilder();

        for (Piece piece : pieces) {

            result.append(
                    read(
                            piece,
                            0,
                            piece.getLength()));
        }

        return result.toString();
    }

    public int getDocumentOffset(int targetRow, int targetColumn) {

        int row = 0;
        int column = 0;
        int documentOffset = 0;

        for (Piece piece : pieces) {

            String text = read(piece, 0, piece.getLength());

            for (int i = 0; i < text.length(); i++) {

                if (row == targetRow && column == targetColumn) {
                    return documentOffset;
                }

                char ch = text.charAt(i);

                documentOffset++;

                if (ch == '\n') {
                    row++;
                    column = 0;
                } else {
                    column++;
                }
            }
        }

        return documentOffset;
    }

    public String getLine(int targetRow) {

        int row = 0;
        StringBuilder line = new StringBuilder();

        for (Piece piece : pieces) {

            String text = read(piece, 0, piece.getLength());

            for (int i = 0; i < text.length(); i++) {

                char ch = text.charAt(i);

                if (row == targetRow) {

                    if (ch == '\n') {
                        return line.toString();
                    }

                    line.append(ch);
                }

                if (ch == '\n') {
                    row++;

                    if (row > targetRow) {
                        return line.toString();
                    }
                }
            }
        }

        return line.toString();
    }


    public int getLineCount() {

    int count = 1;

    for (Piece piece : pieces) {

        String text = read(
                piece,
                0,
                piece.getLength()
        );

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '\n') {
                count++;
            }
        }
    }

    return count;
}
}