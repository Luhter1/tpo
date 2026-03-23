package lab1.task3.models;

import java.util.ArrayList;
import java.util.List;

public class PersonGroup extends SceneObject {

  private final List<Person> people;

  public PersonGroup(String name) {
    super(name);
    this.people = new ArrayList<>();
  }

  public void addPerson(Person person) {
    people.add(person);
  }

  public List<Person> getPeople() {
    return new ArrayList<>(people);
  }

  public void crowdTogether() {
    System.out.println(getName() + " сгрудились плотнее.");
    for (Person person : people) {
      person.crowdTogether();
    }
  }

  public void waitForEnd() {
    System.out.println(getName() + " стали ждать конца.");
    for (Person person : people) {
      person.waitForEnd();
    }
  }

  public int getSize() {
    return people.size();
  }
}
