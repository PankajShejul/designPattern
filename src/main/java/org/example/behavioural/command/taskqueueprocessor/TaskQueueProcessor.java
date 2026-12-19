package org.example.behavioural.command.taskqueueprocessor;

import java.util.concurrent.BlockingQueue;

public class TaskQueueProcessor {
    private final BlockingQueue<TaskCommand> taskQueue;

    public TaskQueueProcessor(BlockingQueue<TaskCommand> taskQueue) {
        this.taskQueue = taskQueue;
    }

    public void enqueue(TaskCommand task) {
        this.taskQueue.offer(task);
    }

    public void processNext() {
        TaskCommand task = taskQueue.poll();
        if(task==null) {
            return;
        }
        int attempts = 0;
        while(attempts < task.getMaskRetries()) {
            try {
                task.execute();

            } catch (Exception e) {
                attempts++;
                if (attempts >= task.getMaskRetries()) {
//                    handleFailedTask(task, e);
                }
            }
        }
    }
}
