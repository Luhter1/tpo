package lab1.task3.commands;

import lab1.task3.models.PersonGroup;

import java.util.Objects;

public class CrowdTogetherCommand implements Command {

  private final PersonGroup group;

  public CrowdTogetherCommand(PersonGroup group) {
    this.group = Objects.requireNonNull(group, "Группа не может быть null");
  }

  @Override
  public void execute() {
    group.crowdTogether();
  }
}
