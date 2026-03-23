package lab1.task3.commands;

import lab1.task3.models.ComputerBank;
import lab1.task3.models.Corner;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class MetalStreamFlowCommandTest {

  @Test
  void testMetalStreamFlowCommandExecution() {
    ComputerBank bank = new ComputerBank("Компьютерный банк");
    bank.melt();
    Corner corner = new Corner("Угол");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    MetalStreamFlowCommand command = new MetalStreamFlowCommand(bank, corner);
    command.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("Густые ручейки расплавленного металла заползают в Угол."));
  }

  @Test
  void testMetalStreamFlowCommandWithoutMelting() {
    ComputerBank bank = new ComputerBank("Банк");
    Corner corner = new Corner("Угол");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    MetalStreamFlowCommand command = new MetalStreamFlowCommand(bank, corner);
    command.execute();

    assertEquals("", outputStream.toString());
  }

  @Test
  void testMetalStreamFlowCommandWithNullSource() {
    Corner corner = new Corner("Угол");

    assertThrows(NullPointerException.class, () -> {
      new MetalStreamFlowCommand(null, corner);
    });
  }

  @Test
  void testMetalStreamFlowCommandWithNullDestination() {
    ComputerBank bank = new ComputerBank("Банк");

    assertThrows(NullPointerException.class, () -> {
      new MetalStreamFlowCommand(bank, null);
    });
  }
}
