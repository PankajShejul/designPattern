package org.example.behavioural.command.texteditor;

import org.example.behavioural.command.texteditor.dto.TextDocument;

public class InsertTextCommand implements TextCommand {
    private final TextDocument textDocument;
    private final int position;
    private final String textToInsert;

    public InsertTextCommand(TextDocument textDocument, int position, String textToInsert) {
        this.textDocument = textDocument;
        this.position = position;
        this.textToInsert = textToInsert;
    }

    @Override
    public void execute() {
        textDocument.insertAt(position, textToInsert);
    }

    @Override
    public void undo() {
        textDocument.deleteRange(position, position+textToInsert.length());
    }

    @Override
    public String getDescription() {
        return "Insert '" + textToInsert + "' at position " + position;
    }
}
