package io.github.kaviarasan.cte.queue;

import io.github.kaviarasan.cte.core.AbstractTask;
import io.github.kaviarasan.cte.core.Task;
import io.github.kaviarasan.cte.core.TaskStatus;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class InMemoryTaskQueue implements TaskQueue {

    private final BlockingQueue<Task> queue;

    public InMemoryTaskQueue(int capacity) {
        this.queue = new LinkedBlockingQueue<>(capacity);
    }

    public Task take() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }
    public void submit(Task task) throws InterruptedException {
        taskSafeStatus(task);
    }

    private void taskSafeStatus(Task task) {
        if(task != null) {
            task.markQueued();
            try {
                queue.put(task);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

}
