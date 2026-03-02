package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.user.User;

public class DeleteAccount implements Command {

    /**
     * Executes the "delete account" command. This deletes a user's
     * account if the account exists,
     * the IBAN matches the given account, and the balance is zero.
     * If successful, it adds a status message indicating
     * the account has been deleted.
     * If the account could not be deleted,
     * it adds an error message indicating the failure.
     *
     * @param system The core banking system containing all users and their accounts.
     * @param command The command input containing metadata like the email of the user,
     *                account details, and timestamp.
     * @param output The array node where the result (success or error status) will be added.
     */

    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        boolean deleted = false;
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(command.getAccount())
                            && account.getBalance() == 0) {
                       user.getAccounts().remove(account);

                       ObjectMapper mapper = new ObjectMapper();
                       ObjectNode objectNode = mapper.createObjectNode();
                       objectNode.put("command", command.getCommand());
                       ObjectNode status = mapper.createObjectNode();
                       status.put("success", "Account deleted");
                       status.put("timestamp", command.getTimestamp());
                       objectNode.set("output", mapper.valueToTree(status));
                       objectNode.put("timestamp", command.getTimestamp());
                       output.add(objectNode);
                       deleted = true;

                       break;
                    }
                }
            }
        }

        if (!deleted) {
            ObjectMapper mapper = new ObjectMapper();
            ObjectNode objectNode = mapper.createObjectNode();
            objectNode.put("command", command.getCommand());
            ObjectNode status = mapper.createObjectNode();
            status.put("error",
                    "Account couldn't be deleted - see org.poo.transactions for details");
            status.put("timestamp", command.getTimestamp());
            objectNode.set("output", mapper.valueToTree(status));
            objectNode.put("timestamp", command.getTimestamp());
            output.add(objectNode);
        }
    }
}
