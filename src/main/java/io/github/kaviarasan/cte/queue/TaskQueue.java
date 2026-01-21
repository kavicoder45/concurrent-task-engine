package io.github.kaviarasan.cte.queue;

import io.github.kaviarasan.cte.core.Task;

public interface TaskQueue {
    void submit(Task task) throws  InterruptedException;
    Task take() throws InterruptedException;
    int size();
}
