package org.example.behavioural.command.taskqueueprocessor;

public interface TaskCommand {
    void execute();
    String getTaskType();
    int getMaskRetries();
}
