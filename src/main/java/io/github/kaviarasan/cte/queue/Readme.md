## Usage of this Module. 
In this module, we will explore how should we use the queue to hold the task safely. without queue, if multiple threads are trying to access the same task object, it can lead to inconsistent states and unexpected behavior.

## Blocking Queue
- if we use the normal queue, there is a chance of getting `java.util.NoSuchElementException` when trying to retrieve an element from an empty queue. To avoid this issue, we can use a `BlockingQueue`, which provides thread-safe operations and blocks the retrieving thread until an element becomes available.
- If the queue is empty, the thread trying to take an item waits (blocks) until an item is added
- When putting: If the queue is full (has a fixed capacity), the thread trying to add an item waits (blocks) until space becomes available.
  Without a BlockingQueue, you would have to write complex synchronized, wait(), and notify() logic manually to make sure workers don't try to grab tasks from an empty list or crash the system with a ConcurrentModificationException.

With a BlockingQueue, all that complexity is handled for you:

It is thread-safe: Multiple workers can grab tasks simultaneously without getting the same task twice.

It is efficient: Threads "sleep" while waiting for work instead of running a while(true) loop that consumes 100% CPU

### Common BlockingQueue Types
![img.png](img.png)


What is Protected means ?
What protected means:

A protected method can be accessed only:

Inside the same package, OR

From a subclass

#### Better Design
We say:
Only the Task knows how to change its own status.
So instead of saying:
setStatus(TaskStatus.QUEUED);

We say:

task.markQueued();
That’s like telling the parcel:
“Please stamp yourself as QUEUED”

What If You Make setStatus() Public?

Let’s say you change this:

public void setStatus(TaskStatus newStatus)

Now:

* Queue can change it
* Worker can change it
* API can change it
* Tests can change it
* Anyone can change it

### 🎯 Concurrency Design Lesson (Big One)
- State transitions should be owned by the domain object, not external infrastructure

### 💬 Interview-Level Explanation
**If asked why you did this, say:**

I avoided exposing internal state mutation across packages and instead added explicit lifecycle methods to the Task interface. This keeps state transitions encapsulated, avoids unsafe casting, and allows the queue to remain decoupled from specific task implementations.

## Testing 
![img_1.png](img_1.png)