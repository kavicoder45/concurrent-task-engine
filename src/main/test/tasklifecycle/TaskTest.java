package tasklifecycle;


import io.github.kaviarasan.cte.core.TaskStatus;
import io.github.kaviarasan.cte.queue.InMemoryTaskQueue;
import io.github.kaviarasan.cte.queue.TaskQueue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class TaskTest {
    static class sampleTask extends io.github.kaviarasan.cte.core.AbstractTask {
        @Override
        public void execute() throws Exception {
            markCreated();
            // Simulate task processing
            Thread.sleep(1000);
            markSuccess();

        }
    };

    @Test
    public void testTaskLifecycle(){
        sampleTask t = new sampleTask();
        assertEquals(TaskStatus.CREATED, t.getStatus());
        try {
            t.execute();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(TaskStatus.SUCCESS, t.getStatus());
    }

    @Test
public void testTaskQueueSubmission() throws InterruptedException {
        TaskQueue t = new InMemoryTaskQueue(2);
        t.submit(new TaskTest.sampleTask());
        t.submit(new TaskTest.sampleTask());

        long start = System.currentTimeMillis();

        Thread producer = new Thread(()->{
            try {
                t.submit(new TaskTest.sampleTask());// Blocking Queue should block this.
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producer.start();
        Thread.sleep(1000);
        assertTrue(producer.isAlive()); //still blocked.

        t.take();
        producer.join();
        assertFalse(producer.isAlive());
    }

}


