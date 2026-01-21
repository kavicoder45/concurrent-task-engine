package io.github.kaviarasan.cte.core;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

public abstract class AbstractTask implements Task {

    private final String id = UUID.randomUUID().toString();
    private final AtomicReference<TaskStatus> status = new AtomicReference<TaskStatus>(TaskStatus.CREATED);

    @Override
    public String getId() {
        return id;
    }
    @Override
    public TaskStatus getStatus() {
        return status.get();
    }
    protected void setStatus(TaskStatus newstatus) {
        status.set(newstatus);
    }

    @Override
    public void markQueued() {
        setStatus(TaskStatus.QUEUED);
    }
    void markFailed() {
        setStatus(TaskStatus.FAILED);
    }
    @Override
    public void markRunning() {
        setStatus(TaskStatus.RUNNING);
    }
    @Override
    public void markSuccess() {
        setStatus(TaskStatus.SUCCESS);
    }
    @Override
    public void markCreated() {
        setStatus(TaskStatus.CREATED);
    }
    @Override
    public void markFailure() {
        setStatus(TaskStatus.FAILED);
    }
}
