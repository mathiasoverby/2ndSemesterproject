/* Command for exiting program
 */
package dk.sdu.ecommerceprototype.pim;
class CommandExit extends BaseCommand implements Command {
  CommandExit() {
    description = "Afslut værktøjet.";
  }
  @Override
  public void execute (String command, String parameters[]) {
    Registry.IsDone = false;
  }
}
