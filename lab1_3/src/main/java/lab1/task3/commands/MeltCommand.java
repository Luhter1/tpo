package lab1.task3.commands;

import lab1.task3.interfaces.Meltable;

import java.util.Objects;

public class MeltCommand implements Command {

  private final Meltable target;

  public MeltCommand(Meltable target) {
    this.target = Objects.requireNonNull(target, "Цель не может быть null");
  }

  @Override
  public void execute() {
    target.melt();
  }
}
