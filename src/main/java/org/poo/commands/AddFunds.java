package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.user.User;

/**
 * This class represents the command for adding funds to a user's account
 * within the banking system.
 * It searches for the specified account by IBAN and adds
 * the provided amount to the account balance.
 */
public class AddFunds implements Command {

    /**
     * Executes the "add funds" command. This searches for
     * the account based on the provided IBAN
     * and adds the specified amount to the account's balance.
     *
     * @param system The core banking system containing all users
     *               and their accounts.
     * @param command The command input containing metadata such as
     *                the account IBAN and the amount to add.
     * @param output The array node where the result will be added
     *               (though it is not used in this implementation).
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        for (User user : system.getUsers()) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(command.getAccount())) {
                    account.setBalance(account.getBalance() + command.getAmount());
                }
            }
        }
    }
}
