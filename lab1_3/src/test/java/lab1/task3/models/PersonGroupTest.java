package lab1.task3.models;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class PersonGroupTest {

  @Test
  void testPersonGroupCreation() {
    PersonGroup group = new PersonGroup("Они");
    assertEquals("Они", group.getName());
    assertEquals(0, group.getSize());
  }

  @Test
  void testAddPerson() {
    PersonGroup group = new PersonGroup("Группа");
    Person person = new Person("Артур");

    group.addPerson(person);

    assertEquals(1, group.getSize());
    assertEquals(1, group.getPeople().size());
    assertEquals("Артур", group.getPeople().get(0).getName());
  }

  @Test
  void testAddMultiplePeople() {
    PersonGroup group = new PersonGroup("Группа");
    group.addPerson(new Person("Артур"));
    group.addPerson(new Person("Форд"));
    group.addPerson(new Person("Триллиан"));

    assertEquals(3, group.getSize());
  }

  @Test
  void testCrowdTogether() {
    PersonGroup group = new PersonGroup("Они");
    group.addPerson(new Person("Артур"));
    group.addPerson(new Person("Форд"));

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    group.crowdTogether();

    String output = outputStream.toString();
    assertTrue(output.contains("Они сгрудились плотнее."));
    assertTrue(output.contains("Артур сгрудился плотнее."));
    assertTrue(output.contains("Форд сгрудился плотнее."));
  }

  @Test
  void testWaitForEnd() {
    PersonGroup group = new PersonGroup("Они");
    Person arthur = new Person("Артур");
    Person ford = new Person("Форд");
    group.addPerson(arthur);
    group.addPerson(ford);

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    group.waitForEnd();

    assertTrue(arthur.isWaiting());
    assertTrue(ford.isWaiting());

    String output = outputStream.toString();
    assertTrue(output.contains("Они стали ждать конца."));
    assertTrue(output.contains("Артур стал ждать конца."));
    assertTrue(output.contains("Форд стал ждать конца."));
  }

  @Test
  void testGetPeopleReturnsDefensiveCopy() {
    PersonGroup group = new PersonGroup("Группа");
    Person person = new Person("Артур");
    group.addPerson(person);

    var people = group.getPeople();
    people.clear();

    assertEquals(1, group.getSize());
  }
}
