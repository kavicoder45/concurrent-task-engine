package tasklifecycle;


import io.github.kaviarasan.cte.core.TaskStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TaskTest {
    static class sampleTask extends io.github.kaviarasan.cte.core.AbstractTask {
        @Override
        public void execute() throws Exception {
            setStatus(TaskStatus.CREATED);
            // Simulate task processing
            Thread.sleep(1000);
            setStatus(io.github.kaviarasan.cte.core.TaskStatus.SUCCESS);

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
}


