package lab1.task3.models;

public class Person extends SceneObject {

  private boolean isWaiting;

  public Person(String name) {
    super(name);
    this.isWaiting = false;
  }

  public boolean isWaiting() {
    return isWaiting;
  }

  public void setWaiting(boolean waiting) {
    isWaiting = waiting;
  }

  public void crowdTogether() {
    System.out.println(getName() + " сгрудился плотнее.");
  }

  public void waitForEnd() {
    this.isWaiting = true;
    System.out.println(getName() + " стал ждать конца.");
  }
}
