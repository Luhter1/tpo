package lab1.task3.models;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class ComputerBankTest {

  @Test
  void testComputerBankCreation() {
    ComputerBank bank = new ComputerBank("Компьютерный банк");
    assertEquals("Компьютерный банк", bank.getName());
    assertFalse(bank.isCrumbling());
    assertEquals(0.0, bank.getDestructionLevel());
    assertFalse(bank.isMelted());
    assertFalse(bank.hasMetalStreams());
  }

  @Test
  void testCrumble() {
    ComputerBank bank = new ComputerBank("Банк");
    Person observer = new Person("Артур");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    bank.crumble(observer);

    assertTrue(bank.isCrumbling());
    assertEquals(0.5, bank.getDestructionLevel());
    String output = outputStream.toString();
    assertTrue(output.contains("Банк начал понемногу разваливаться на куски."));
  }

  @Test
  void testCrumbleAgain() {
    ComputerBank bank = new ComputerBank("Банк");
    Person observer = new Person("Артур");

    ByteArrayOutputStream firstOutput = new ByteArrayOutputStream();
    System.setOut(new PrintStream(firstOutput));
    bank.crumble(observer);

    ByteArrayOutputStream secondOutput = new ByteArrayOutputStream();
    System.setOut(new PrintStream(secondOutput));
    bank.crumble(observer);

    String output = secondOutput.toString();
    assertTrue(output.contains("наблюдает, как Банк продолжает разваливаться."));
  }

  @Test
  void testMelt() {
    ComputerBank bank = new ComputerBank("Банк");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    bank.melt();

    assertTrue(bank.isMelted());
    assertTrue(bank.hasMetalStreams());
    String output = outputStream.toString();
    assertTrue(output.contains("Лицевая сторона Банк почти вся расплавилась."));
    assertTrue(output.contains("Густые ручейки расплавленного металла начали заползать в угол."));
  }

  @Test
  void testMeltTwice() {
    ComputerBank bank = new ComputerBank("Банк");

    ByteArrayOutputStream firstOutput = new ByteArrayOutputStream();
    System.setOut(new PrintStream(firstOutput));
    bank.melt();

    ByteArrayOutputStream secondOutput = new ByteArrayOutputStream();
    System.setOut(new PrintStream(secondOutput));
    bank.melt();

    assertEquals("", secondOutput.toString());
  }
}
