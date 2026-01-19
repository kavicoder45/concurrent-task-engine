To refer to SampleTask inside TestTaskLifecycle without creating a separate file or a top-level class, you have three main options depending on how you intend to use the task.1. Static Inner Class (Best for organization)You can move the SampleTask definition inside TestTaskLifecycle. By making it static, it behaves like a normal class but is "scoped" inside the parent.Javapublic class TestTaskLifeCycle {

    // Static inner class
    static class SampleTask extends io.github.kaviarasan.cte.core.AbstractTask {
        @Override
        public void execute() throws Exception {
            setStatus(TaskStatus.CREATED);
            Thread.sleep(1000);
            setStatus(io.github.kaviarasan.cte.core.TaskStatus.SUCCESS);
        }
    }

    public void runTest() {
        SampleTask task = new SampleTask(); // Refer to it directly
        // task.execute();
    }
}
2. Anonymous Inner Class (Best for one-time use)If you only need this specific task logic once inside a method, you can define and instantiate it at the same time. You don't even need to give the class a name like "SampleTask."Javapublic class TestTaskLifeCycle {
   public void runTest() {
   // Defining and creating the object on the fly
   AbstractTask task = new AbstractTask() {
   @Override
   public void execute() throws Exception {
   setStatus(TaskStatus.CREATED);
   Thread.sleep(1000);
   setStatus(TaskStatus.SUCCESS);
   }
   };

        // You now have a reference to the object in the 'task' variable
   }
   }
3. Local Class (Best for logic hidden inside a method)You can actually define a class inside a method. It is only visible within that specific method.Javapublic class TestTaskLifeCycle {
   public void startProcess() {

        class LocalSampleTask extends AbstractTask {
            @Override
            public void execute() throws Exception {
                setStatus(TaskStatus.SUCCESS);
            }
        }

        LocalSampleTask myTask = new LocalSampleTask();
   }
   }
   Comparison of the three approachesFeatureStatic Inner ClassAnonymous Inner ClassLocal ClassReusabilityCan be used by any method in TestTaskLifeCycle.Only used where it is defined.Only used within that method.ReadabilityCleanest for complex logic.Can get messy if the method is long.Good for keeping logic very localized.NameHas a name (SampleTask).No name.Has a name.

## Note 
- older version of junit doesn't support java 21.it will throw ClassCircularityError. so please use junit version 5.10.0 or above.