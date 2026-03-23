package lab1.task3;

import lab1.task3.commands.*;
import lab1.task3.controllers.Scenario;
import lab1.task3.models.*;

public class App {
  public static void main(String[] args) {
    // Создаем объекты сцены
    ComputerBank computerBank = new ComputerBank("Компьютерный банк");
    Corner corner = new Corner("Угол");

    Person person1 = new Person("Человек");
    Person person2 = new Person("Еще один человек");
    Person person3 = new Person("Третий человек");

    PersonGroup group = new PersonGroup("Они");
    group.addPerson(person1);
    group.addPerson(person2);
    group.addPerson(person3);

    corner.occupy(group);

    // Создаем сценарий
    Scenario scenario = new Scenario();

    // Добавляем команды согласно тексту
    scenario.addCommand(new BombardCommand(computerBank, person1));
    scenario.addCommand(new MeltCommand(computerBank));
    scenario.addCommand(new MetalStreamFlowCommand(computerBank, corner));
    scenario.addCommand(new CrowdTogetherCommand(group));
    scenario.addCommand(new WaitForEndCommand(group));

    // Выполняем сценарий
    System.out.println("=== Сценарий бомбардировки ===");
    scenario.execute();
  }
}
