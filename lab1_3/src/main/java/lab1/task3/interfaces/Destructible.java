package lab1.task3.interfaces;

import lab1.task3.models.Person;

public interface Destructible {
  void crumble(Person observer);
  boolean isCrumbling();
  double getDestructionLevel();
}
