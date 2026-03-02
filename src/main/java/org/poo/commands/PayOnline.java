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

public class PayOnline implements Command {

    /**
     * Executes the "pay online" command. This handles the online
     * payment process by checking the user's card status, verifying sufficient
     * funds, and performing the necessary currency conversion
     * if the account's currency is different from the command's currency.
     * It updates the account balance and records the transaction.
     * If the card is frozen or the account has insufficient funds,
     * it records the transaction with an appropriate description.
     * In case the card is not found, it generates a "Card not found" response.
     *
     * @param system The core banking system containing all users,
     *               accounts, and conversion rates.
     * @param command The command input containing metadata like the email,
     *                card details, payment amount,
     *                currency, and timestamp.
     * @param output The array node where the structured JSON result will be added.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        Transaction transaction = new Transaction();
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                for (Account account : user.getAccounts()) {
                    for (Card card : account.getCards()) {
                        if (card.getCardNumber().equals(command.getCardNumber())) {
                            if (card.getStatus().equals("frozen")) {
                                transaction.setDescription("The card is frozen");
                                transaction.setTimestamp(command.getTimestamp());
                                user.getTransactions().add(transaction);
                                return;
                            }

                            if (!account.getCurrency().equals(command.getCurrency())) {
                                double exchangeRate =
                                        system.getConversionRate().findConversionRate(command.getCurrency(), account.getCurrency());
                                double moneyInAccountCurrency = command.getAmount() * exchangeRate;

                                if (account.getBalance() < moneyInAccountCurrency) {
                                   transaction.setDescription("Insufficient funds");
                                   transaction.setTimestamp(command.getTimestamp());
                                   user.getTransactions().add(transaction);
                                    return;
                                }
                                account.setBalance(account.getBalance() - moneyInAccountCurrency);

                                transaction.setOnlinePaymentAmount(moneyInAccountCurrency);
                                transaction.setCommerciant(command.getCommerciant());
                                transaction.setTimestamp(command.getTimestamp());
                                transaction.setDescription("Card payment");
                                user.getTransactions().add(transaction);

                            } else if (account.getBalance() > command.getAmount()) {
                                account.setBalance(account.getBalance() - command.getAmount());

                                transaction.setOnlinePaymentAmount(command.getAmount());
                                transaction.setCommerciant(command.getCommerciant());
                                transaction.setTimestamp(command.getTimestamp());
                                transaction.setDescription("Card payment");
                                user.getTransactions().add(transaction);

                                return;
                            }
                        return;
                        }
                    }
                }
            }
        }

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode objectNode = mapper.createObjectNode();
        objectNode.put("command", command.getCommand());
        ObjectNode status = mapper.createObjectNode();
        status.put("timestamp", command.getTimestamp());
        status.put("description", "Card not found");
        objectNode.set("output", mapper.valueToTree(status));
        objectNode.put("timestamp", command.getTimestamp());
        output.add(objectNode);
    }
}
