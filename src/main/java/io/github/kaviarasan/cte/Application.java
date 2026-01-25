package io.github.kaviarasan.cte;


import io.github.kaviarasan.cte.queue.InMemoryTaskQueue;
import io.github.kaviarasan.cte.queue.TaskQueue;
import io.github.kaviarasan.cte.worker.Worker;

public class Application {
    static class sampleTask extends io.github.kaviarasan.cte.core.AbstractTask {
        @Override
        public void execute() throws Exception {
            markCreated();
            // Simulate task processing
            System.out.println("Task is Executing: " + getId());
            Thread.sleep(1000);
            markSuccess();

        }
    };
    public static void main(String[] args) throws InterruptedException {
       TaskQueue taskQueue = new InMemoryTaskQueue(10);
         System.out.println("Task Queue initialized with size: " + taskQueue.size());

         for(int i=0;i<3;i++)
         {
             Worker worker = new Worker(taskQueue);
             Thread thread = new Thread(worker , "Worker-" + (i+1));
             thread.start();

         }

         //submit tasks to the queue here
        for(int i=0;i<10;i++)
        {
            taskQueue.submit(new sampleTask());
        }
    }
}
