package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.user.User;

public class SetAlias implements Command {

    /**
     * Handles the command to set an alias for a specified account.
     * This updates the alias associated with the account identified by the provided IBAN.
     * @param system The banking system containing user data and account details.
     * @param command The command input containing account information and the alias to set.
     * @param output The output node to store the result of the execution.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(command.getAccount())) {
                        account.setAlias(command.getAlias());
                    }
                }
            }
        }
    }
}
