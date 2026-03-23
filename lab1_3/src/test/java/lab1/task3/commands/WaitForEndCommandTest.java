package lab1.task3.commands;

import lab1.task3.models.Person;
import lab1.task3.models.PersonGroup;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class WaitForEndCommandTest {

  @Test
  void testWaitForEndCommandExecution() {
    PersonGroup group = new PersonGroup("Они");
    Person arthur = new Person("Артур");
    Person ford = new Person("Форд");
    group.addPerson(arthur);
    group.addPerson(ford);

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    WaitForEndCommand command = new WaitForEndCommand(group);
    command.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("Они стали ждать конца."));
    assertTrue(output.contains("Артур стал ждать конца."));
    assertTrue(output.contains("Форд стал ждать конца."));
    assertTrue(arthur.isWaiting());
    assertTrue(ford.isWaiting());
  }

  @Test
  void testWaitForEndCommandWithEmptyGroup() {
    PersonGroup group = new PersonGroup("Одиночки");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    WaitForEndCommand command = new WaitForEndCommand(group);
    command.execute();

    assertTrue(outputStream.toString().contains("Одиночки стали ждать конца."));
  }

  @Test
  void testWaitForEndCommandWithNullGroup() {
    assertThrows(NullPointerException.class, () -> {
      new WaitForEndCommand(null);
    });
  }

  @Test
  void testWaitForEndCommandSetsWaitingFlag() {
    PersonGroup group = new PersonGroup("Группа");
    Person person = new Person("Артур");
    group.addPerson(person);

    WaitForEndCommand command = new WaitForEndCommand(group);
    command.execute();

    assertTrue(person.isWaiting());
  }
}
