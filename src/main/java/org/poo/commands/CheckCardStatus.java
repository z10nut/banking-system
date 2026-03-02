package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.accounts.Account;
import org.poo.cards.Card;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;

/**
 * This class represents the command for checking the status
 * of a card within the banking system.
 * It verifies if a card exists in the user's accounts and
 * checks whether the balance has fallen below
 * the account limit, which would set the card to be frozen.
 * If the card is found, the status is updated
 * accordingly, and a transaction record is created.
 *
 * <p>If the card is not found, an error message is added to the output.</p>
 */
public class CheckCardStatus implements Command {

    /**
     * Executes the "check card status" command. This checks if
     * the card exists in the user's account,
     * verifies if the account balance is below or equal to the
     * account limit, and if so, freezes the card.
     * A transaction record is created for this action, and the
     * result is formatted in JSON output.
     *
     * @param system The core banking system containing all users,
     *               accounts, and cards.
     * @param command The command input containing metadata such as
     *                the card number and timestamp.
     * @param output The array node where the result will be added.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        boolean found = false;
        Transaction transaction = new Transaction();
        transaction.setTimestamp(command.getTimestamp());

        for (User user : system.getUsers()) {
            for (Account account : user.getAccounts()) {
                for (Card card : account.getCards()) {
                    if (card.getCardNumber().equals(command.getCardNumber())) {
                        found = true;
                        if (account.getBalance() <= account.getAccountLimit()) {
                            transaction.setDescription("You have reached the minimum amount of "
                                    + "funds, the card will be frozen");
                            card.setStatus("frozen");
                            user.getTransactions().add(transaction);
                        }
                    }
                }
            }
        }
        if (!found) {
            ObjectMapper mapper = new ObjectMapper();
            ObjectNode objectNode = mapper.createObjectNode();
            objectNode.put("command", command.getCommand());
            ObjectNode aux = mapper.createObjectNode();
            aux.put("timestamp", command.getTimestamp());
            aux.put("description", "Card not found");
            objectNode.set("output", mapper.valueToTree(aux));
            objectNode.put("timestamp", command.getTimestamp());
            output.add(objectNode);
        }
    }
}
