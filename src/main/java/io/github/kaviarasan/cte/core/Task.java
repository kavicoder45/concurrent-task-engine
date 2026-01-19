package io.github.kaviarasan.cte.core;

public interface Task {
  String getId();
  TaskStatus getStatus();
  void execute() throws Exception;
}
