package lab1.task3.commands;

import lab1.task3.models.ComputerBank;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class MeltCommandTest {

  @Test
  void testMeltCommandExecution() {
    ComputerBank bank = new ComputerBank("Компьютерный банк");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    MeltCommand command = new MeltCommand(bank);
    command.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("Лицевая сторона Компьютерный банк почти вся расплавилась."));
    assertTrue(output.contains("Густые ручейки расплавленного металла начали заползать в угол."));
    assertTrue(bank.isMelted());
    assertTrue(bank.hasMetalStreams());
  }

  @Test
  void testMeltCommandWithNullTarget() {
    assertThrows(NullPointerException.class, () -> {
      new MeltCommand(null);
    });
  }

  @Test
  void testMeltCommandTwice() {
    ComputerBank bank = new ComputerBank("Банк");
    MeltCommand command = new MeltCommand(bank);

    ByteArrayOutputStream firstOutput = new ByteArrayOutputStream();
    System.setOut(new PrintStream(firstOutput));
    command.execute();

    ByteArrayOutputStream secondOutput = new ByteArrayOutputStream();
    System.setOut(new PrintStream(secondOutput));
    command.execute();

    assertEquals("", secondOutput.toString());
  }
}
