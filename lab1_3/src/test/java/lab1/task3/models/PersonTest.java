package lab1.task3.models;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

  @Test
  void testPersonCreation() {
    Person person = new Person("Артур");
    assertEquals("Артур", person.getName());
    assertFalse(person.isWaiting());
  }

  @Test
  void testSetWaiting() {
    Person person = new Person("Форд");
    person.setWaiting(true);
    assertTrue(person.isWaiting());
  }

  @Test
  void testCrowdTogether() {
    Person person = new Person("Триллиан");
    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    person.crowdTogether();

    String expectedOutput = "Триллиан сгрудился плотнее.\n";
    assertEquals(expectedOutput, outputStream.toString());
  }

  @Test
  void testWaitForEnd() {
    Person person = new Person("Марвин");
    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    person.waitForEnd();

    assertTrue(person.isWaiting());
    String expectedOutput = "Марвин стал ждать конца.\n";
    assertEquals(expectedOutput, outputStream.toString());
  }
}
