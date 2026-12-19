package org.example.behavioural.command.texteditor;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
    private final Deque<TextCommand> undoStack = new ArrayDeque<>();
    private final Deque<TextCommand> redoStack = new ArrayDeque<>();

    public void executeCommand(TextCommand command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }

    public void undo() {
        if(undoStack.isEmpty()) {
            throw new IllegalStateException("Nothing to Undo");
        }
        TextCommand command = undoStack.pop();
        command.undo();
        redoStack.push(command);
    }

    public void redo() {
        if(redoStack.isEmpty()) {
            throw new IllegalStateException("nothing to redo");
        }
        TextCommand command = redoStack.pop();
        command.execute();
        undoStack.push(command);
    }
}
