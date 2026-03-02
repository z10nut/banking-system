package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.cards.OneTimeCard;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;
import org.poo.utils.Utils;

public class CreateOneTimeCard implements Command {

    /**
     * Executes the "create one-time card" command. This creates
     * a new one-time card for a user's account
     * with a generated card number, sets the card status to "active,"
     * and adds the card to the account's list of cards.
     * A transaction is created to record the creation of the new card,
     * including the account details, card number,
     * and the timestamp.
     *
     * @param system The core banking system containing all users and their accounts.
     * @param command The command input containing metadata like the email
     *                of the user, account details, and timestamp.
     * @param output The array node where the result will be added.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(command.getAccount())) {
                        OneTimeCard card = new OneTimeCard();
                        card.setStatus("active");
                        card.setCardNumber(Utils.generateCardNumber());
                        account.getCards().add(card);

                        Transaction transaction = new Transaction();
                        transaction.setAccount(account.getIBAN());
                        transaction.setCard(card.getCardNumber());
                        transaction.setCardHolder(user.getEmail());
                        transaction.setDescription("New card created");
                        transaction.setTimestamp(command.getTimestamp());
                        user.getTransactions().add(transaction);
                    }
                }
            }
        }
    }
}
