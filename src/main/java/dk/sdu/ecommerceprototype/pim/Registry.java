/* Command registry
 */

package dk.sdu.ecommerceprototype.pim;


import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Registry {
  Command fallback;
  Map<String, Command> commands = new HashMap<String, Command>();

  static boolean IsDone = true;

  static Scanner scanner = new Scanner(System.in);

  static CommandUnknown cmd = new CommandUnknown();
  static Registry registry = new Registry(cmd);
  
  Registry(Command fallback) {
    this.fallback = fallback;
  }
  
  public void register (String name, Command command) {
    commands.put(name, command);
  }
  
  public void dispatch (String line) {
    String[] elements = line.split(" ");
    String command = elements[0];
    String[] parameters = getParameters(elements);
    Command handler = getCommand(command);
    (handler==null ? fallback : handler).execute(command, parameters);
  }
  
  public Command getCommand (String commandName) {
    return commands.get(commandName);
  }
  
  public String[] getCommandNames () {
    return commands.keySet().toArray(new String[0]);
  }
  
  // helpers
  
  private String[] getParameters (String[] input) {
    String[] output = new String[input.length-1];
    for (int i=0 ; i<output.length ; i++) {
      output[i] = input[i+1];
    }
    return output;
  }

  private static void initRegistry () {
    Command cmdExit = new CommandExit();
    registry.register("afslut", cmdExit);
    registry.register("database", new CommandDatabase());
    registry.register("tilføj", new CommandCreate());
    registry.register("slet", new CommandDelete());
    registry.register("opdater", new CommandUpdate());
    registry.register("prisopdater", new CommandUpdatePrice());
    registry.register("søg", new CommandSearch());
    registry.register("hjælp", new CommandHelp(registry));

  }

  public static void main (String args[]) {
    System.out.println("Velkommen til PIM værktøjet! Skriv 'hjælp' for at få en liste over kommandoerne.");
    initRegistry();

    while (IsDone) {
      System.out.print("> ");
      String line = scanner.nextLine();
      registry.dispatch(line);
    }
    System.out.println("Værktøj lukket");
  }
}


