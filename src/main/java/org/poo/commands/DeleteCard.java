package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.cards.Card;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;

public class DeleteCard implements Command {

    /**
     * Executes the "delete card" command. This deletes a card
     * associated with a user's account.
     * It checks if the card exists in the specified user's account,
     * removes it, and records a transaction indicating the card destruction.
     *
     * @param system The core banking system containing all users and their accounts.
     * @param command The command input containing metadata like
     *                the email of the user, card details, and timestamp.
     * @param output The array node where the result will be added
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                for (Account account : user.getAccounts()) {
                    for (Card card : account.getCards()) {
                        if (card.getCardNumber().equals(command.getCardNumber())) {
                            account.getCards().remove(card);

                            Transaction transaction = new Transaction();
                            transaction.setAccount(account.getIBAN());
                            transaction.setCard(card.getCardNumber());
                            transaction.setCardHolder(user.getEmail());
                            transaction.setDescription("The card has been destroyed");
                            transaction.setTimestamp(command.getTimestamp());
                            user.getTransactions().add(transaction);

                            break;
                        }
                    }
                }
            }
        }
    }
}
