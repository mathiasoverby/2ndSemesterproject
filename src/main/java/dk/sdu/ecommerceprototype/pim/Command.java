/* Command interface
 */
package dk.sdu.ecommerceprototype.pim;
interface Command {
  void execute (String command, String parameters[]);
  String getDescription ();
}

