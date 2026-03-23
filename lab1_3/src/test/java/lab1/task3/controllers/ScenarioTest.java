package lab1.task3.controllers;

import lab1.task3.commands.BombardCommand;
import lab1.task3.commands.CrowdTogetherCommand;
import lab1.task3.commands.MeltCommand;
import lab1.task3.commands.WaitForEndCommand;
import lab1.task3.models.ComputerBank;
import lab1.task3.models.Corner;
import lab1.task3.models.Person;
import lab1.task3.models.PersonGroup;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class ScenarioTest {

  @Test
  void testScenarioExecution() {
    ComputerBank bank = new ComputerBank("Компьютерный банк");
    Corner corner = new Corner("Угол");
    Person observer = new Person("Артур");
    PersonGroup group = new PersonGroup("Они");
    group.addPerson(new Person("Форд"));
    group.addPerson(new Person("Триллиан"));

    Scenario scenario = new Scenario();
    scenario.addCommand(new BombardCommand(bank, observer));
    scenario.addCommand(new MeltCommand(bank));
    scenario.addCommand(new CrowdTogetherCommand(group));
    scenario.addCommand(new WaitForEndCommand(group));

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    scenario.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("* Бомбардировка возобновилась"));
    assertTrue(output.contains("* Лицевая сторона Компьютерный банк почти вся расплавилась"));
    assertTrue(output.contains("* Они сгрудились плотнее"));
    assertTrue(output.contains("* Они стали ждать конца"));
  }

  @Test
  void testEmptyScenario() {
    Scenario scenario = new Scenario();

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    scenario.execute();

    assertEquals("", outputStream.toString());
  }

  @Test
  void testScenarioWithSingleCommand() {
    PersonGroup group = new PersonGroup("Они");
    group.addPerson(new Person("Артур"));

    Scenario scenario = new Scenario();
    scenario.addCommand(new CrowdTogetherCommand(group));

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    scenario.execute();

    String output = outputStream.toString();
    assertTrue(output.contains("* Они сгрудились плотнее."));
  }

  @Test
  void testScenarioAddCommand() {
    Scenario scenario = new Scenario();
    PersonGroup group = new PersonGroup("Группа");
    CrowdTogetherCommand command = new CrowdTogetherCommand(group);

    scenario.addCommand(command);

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));

    scenario.execute();

    assertEquals(1, outputStream.toString().lines().count());
  }
}
