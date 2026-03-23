package lab1.task3.commands;

import lab1.task3.interfaces.Destructible;
import lab1.task3.models.Person;

import java.util.Objects;

public class BombardCommand implements Command {

  private final Destructible target;
  private final Person observer;

  public BombardCommand(Destructible target, Person observer) {
    this.target = Objects.requireNonNull(target, "Цель не может быть null");
    this.observer = Objects.requireNonNull(observer, "Наблюдатель не может быть null");
  }

  @Override
  public void execute() {
    System.out.println("Бомбардировка возобновилась. Жар и шум были невообразимыми.");
    target.crumble(observer);
  }
}
