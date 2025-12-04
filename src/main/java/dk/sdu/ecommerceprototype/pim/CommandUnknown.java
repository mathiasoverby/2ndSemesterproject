/* Fallback for when a command is not implemented
 */

package dk.sdu.ecommerceprototype.pim;
class CommandUnknown extends BaseCommand implements Command {
  @Override
  public void execute (String command, String parameters[]) {
    System.out.println("'"+command+"' er ikke en kommando. Prøv 'hjælp' kommandoen.");
  }
}
