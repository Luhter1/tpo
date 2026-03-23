package lab1.task3.commands;

import lab1.task3.models.ComputerBank;
import lab1.task3.models.Person;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class BombardCommandTest {

  @Test
  void testBombardCommandExecution() {
    ComputerBank bank = new ComputerBank("Компьютерный банк");
    Person observer = new Person("Артур");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    BombardCommand command = new BombardCommand(bank, observer);
    command.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("Бомбардировка возобновилась. Жар и шум были невообразимыми."));
    assertTrue(output.contains("Компьютерный банк начал понемногу разваливаться на куски."));
    assertTrue(bank.isCrumbling());
  }

  @Test
  void testBombardCommandWithNullTarget() {
    Person observer = new Person("Артур");

    assertThrows(NullPointerException.class, () -> {
      new BombardCommand(null, observer);
    });
  }

  @Test
  void testBombardCommandWithNullObserver() {
    ComputerBank bank = new ComputerBank("Банк");

    assertThrows(NullPointerException.class, () -> {
      new BombardCommand(bank, null);
    });
  }
}
