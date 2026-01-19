package io.github.kaviarasan.cte;

import io.github.kaviarasan.cte.core.TaskStatus;

public class Application {
    public static void main(String[] args) {
        System.out.println("Concurrent Task Processing Engine Started...!");
        System.out.println("Task status" + TaskStatus.QUEUED);
    }
}
