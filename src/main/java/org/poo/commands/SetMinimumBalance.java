package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.user.User;


public class SetMinimumBalance implements Command {

    /**
     * Handles the command to set the minimum balance for a specified account.
     * This sets a limit for the account balance to ensure it doesn't go below the specified value.
     * @param system The system containing user data and banking details.
     * @param command The command input containing account information and the minimum balance to set.
     * @param output The output node to store the result of the execution.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        for (User user : system.getUsers()) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(command.getAccount())) {
                    account.setAccountLimit(command.getMinBalance());
                }
            }
        }
    }
}
