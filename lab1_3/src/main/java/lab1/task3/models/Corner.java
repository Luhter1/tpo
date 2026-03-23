package lab1.task3.models;

import lab1.task3.interfaces.Meltable;

public class Corner extends SceneObject {

  private boolean occupied;

  public Corner(String name) {
    super(name);
    this.occupied = false;
  }

  public void occupy(PersonGroup group) {
    this.occupied = true;
    System.out.println(group.getName() + " сидят в углу.");
  }

  public void receiveMetalStreams(Meltable source) {
    if (source.hasMetalStreams()) {
      System.out.println("Густые ручейки расплавленного металла заползают в " + getName() + ".");
    }
  }

  public boolean isOccupied() {
    return occupied;
  }
}
