package lab1.task3.commands;

import lab1.task3.models.PersonGroup;

import java.util.Objects;

public class WaitForEndCommand implements Command {

  private final PersonGroup group;

  public WaitForEndCommand(PersonGroup group) {
    this.group = Objects.requireNonNull(group, "Группа не может быть null");
  }

  @Override
  public void execute() {
    group.waitForEnd();
  }
}
