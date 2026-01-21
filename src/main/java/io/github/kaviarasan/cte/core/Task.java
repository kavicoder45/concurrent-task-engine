package io.github.kaviarasan.cte.core;

public interface Task {
  String getId();
  TaskStatus getStatus();
  void markQueued();
  void markRunning();
  void markSuccess();
  void markFailure();
  void markCreated();
  void execute() throws Exception;
}
