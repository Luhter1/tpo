package lab1.task3.models;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class CornerTest {

  @Test
  void testCornerCreation() {
    Corner corner = new Corner("Угол");
    assertEquals("Угол", corner.getName());
    assertFalse(corner.isOccupied());
  }

  @Test
  void testOccupy() {
    Corner corner = new Corner("Угол");
    PersonGroup group = new PersonGroup("Они");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    corner.occupy(group);

    assertTrue(corner.isOccupied());
    assertEquals("Они сидят в углу.\n", outputStream.toString());
  }

  @Test
  void testReceiveMetalStreamsWithoutMelting() {
    Corner corner = new Corner("Угол");
    ComputerBank bank = new ComputerBank("Банк");

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    corner.receiveMetalStreams(bank);

    assertEquals("", outputStream.toString());
  }

  @Test
  void testReceiveMetalStreamsWithMelting() {
    Corner corner = new Corner("Угол");
    ComputerBank bank = new ComputerBank("Банк");
    bank.melt();

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    corner.receiveMetalStreams(bank);

    String output = outputStream.toString();
    assertTrue(output.contains("Густые ручейки расплавленного металла заползают в Угол."));
  }
}
