package lab1.task3.models;

import lab1.task3.interfaces.Destructible;
import lab1.task3.interfaces.Meltable;

public class ComputerBank extends SceneObject implements Destructible, Meltable {

  private double destructionLevel;
  private boolean melted;
  private boolean metalStreams;

  public ComputerBank(String name) {
    super(name);
    this.destructionLevel = 0.0;
    this.melted = false;
    this.metalStreams = false;
  }

  @Override
  public void crumble(Person observer) {
    if (!isCrumbling()) {
      destructionLevel = 0.5;
      System.out.println(getName() + " начал понемногу разваливаться на куски.");
    } else {
      System.out.println(observer.getName() + " наблюдает, как " + getName() + " продолжает разваливаться.");
    }
  }

  @Override
  public boolean isCrumbling() {
    return destructionLevel > 0;
  }

  @Override
  public double getDestructionLevel() {
    return destructionLevel;
  }

  @Override
  public void melt() {
    if (!melted) {
      melted = true;
      metalStreams = true;
      System.out.println("Лицевая сторона " + getName() + " почти вся расплавилась.");
      System.out.println("Густые ручейки расплавленного металла начали заползать в угол.");
    }
  }

  @Override
  public boolean isMelted() {
    return melted;
  }

  @Override
  public boolean hasMetalStreams() {
    return metalStreams;
  }
}
