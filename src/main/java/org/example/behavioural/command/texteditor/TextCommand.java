package org.example.behavioural.command.texteditor;

public interface TextCommand {
    void execute();
    void undo();
    String getDescription();
}
