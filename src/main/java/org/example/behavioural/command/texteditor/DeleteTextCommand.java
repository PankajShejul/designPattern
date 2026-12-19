package org.example.behavioural.command.texteditor;

import org.example.behavioural.command.texteditor.dto.TextDocument;

public class DeleteTextCommand implements TextCommand {
    private final TextDocument document;
    private final int startPosition;
    private final int endPosition;
    private String deletedText;

    public DeleteTextCommand(TextDocument document, int startPosition, int endPosition) {
        this.document = document;
        this.startPosition = startPosition;
        this.endPosition = endPosition;
    }

    @Override
    public void execute() {
        deletedText = document.getTextRange(startPosition, endPosition);
        document.deleteRange(startPosition, endPosition);
    }

    @Override
    public void undo() {
        document.insertAt(startPosition, deletedText);
    }

    @Override
    public String getDescription() {
        return "Delete text from " + startPosition + " to " + endPosition;
    }
}
