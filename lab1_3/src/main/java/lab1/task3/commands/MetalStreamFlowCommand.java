package lab1.task3.commands;

import lab1.task3.interfaces.Meltable;
import lab1.task3.models.Corner;

import java.util.Objects;

public class MetalStreamFlowCommand implements Command {

  private final Meltable source;
  private final Corner destination;

  public MetalStreamFlowCommand(Meltable source, Corner destination) {
    this.source = Objects.requireNonNull(source, "Источник не может быть null");
    this.destination = Objects.requireNonNull(destination, "Угол не может быть null");
  }

  @Override
  public void execute() {
    destination.receiveMetalStreams(source);
  }
}
