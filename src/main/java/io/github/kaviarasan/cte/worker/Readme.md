# Usage of this module. 
Build Worker threads that continuously pull tasks from the queue and execute them safely. The queue ensures that tasks are handed out one at a time to each worker, preventing multiple workers from executing the same task simultaneously. This design maintains consistent task states and avoids concurrency issues.


## what is the use of Volatile ? 
The `volatile` keyword in Java is used to indicate that a variable's value may be changed by different threads. When a variable is declared as `volatile`, it ensures that: it is always read from and written to the main memory, rather than being cached in a thread's local memory. This guarantees visibility of changes to variables across threads.
eg: 
```java
private volatile boolean isRunning;
public void stop() {
    running = false;
}
```
This method runs in main thread.
But run() is running in worker thread.
Without volatile, worker might never see running=false → infinite loop.
With volatile, worker sees it → exits loop.

## Why queue.take() Throws InterruptedException ?
The `queue.take()` method in Java's `BlockingQueue` interface is designed to retrieve and remove the head of the queue, waiting if necessary until an element becomes available. The reason it throws `InterruptedException` is to handle thread interruptions properly.
When a thread is blocked while waiting for an element to become available in the queue (i.e., when the queue is empty), it can be interrupted by another thread. This interruption is a way to signal that the waiting thread should stop waiting and perform some other action, such as terminating or handling cleanup.


