package lab1.task3.commands;

import lab1.task3.models.Person;
import lab1.task3.models.PersonGroup;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class CrowdTogetherCommandTest {

  @Test
  void testCrowdTogetherCommandExecution() {
    PersonGroup group = new PersonGroup("Они");
    group.addPerson(new Person("Артур"));
    group.addPerson(new Person("Форд"));

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    CrowdTogetherCommand command = new CrowdTogetherCommand(group);
    command.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("Они сгрудились плотнее."));
    assertTrue(output.contains("Артур сгрудился плотнее."));
    assertTrue(output.contains("Форд сгрудился плотнее."));
  }

  @Test
  void testCrowdTogetherCommandWithEmptyGroup() {
    PersonGroup group = new PersonGroup("Пустая группа");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    CrowdTogetherCommand command = new CrowdTogetherCommand(group);
    command.execute();

    assertTrue(outputStream.toString().contains("Пустая группа сгрудились плотнее."));
  }

  @Test
  void testCrowdTogetherCommandWithNullGroup() {
    assertThrows(NullPointerException.class, () -> {
      new CrowdTogetherCommand(null);
    });
  }
}
