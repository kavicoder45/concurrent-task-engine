package io.github.kaviarasan.cte.worker;

import io.github.kaviarasan.cte.core.Task;
import io.github.kaviarasan.cte.queue.TaskQueue;

public class Worker implements Runnable {
    private final TaskQueue queue;
    private volatile boolean running = true;

    public Worker(TaskQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        // Worker thread logic goes here
        System.out.println(Thread.currentThread().getName() + " : started");

        while(running && !Thread.currentThread().isInterrupted()) {
            try{
                Task task = queue.take(); // if no blocking here.
                task.markRunning();

                try{
                    task.execute();
                    task.markSuccess();
                } catch (Exception e) {
                    task.markFailure();
                    System.err.println("Task failed: " + task.getId());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // restore interrupt flag
            }
        }
        System.out.println(Thread.currentThread().getName() + " stopped");
    }

    public void stop(){
        running = false;
    }
}
