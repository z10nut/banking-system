package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;

public class PrintTransactions implements Command {

    /**
     * Executes the "print transactions" command. This retrieves the transactions of a user
     * based on their email and formats them in a structured JSON output.
     *
     * @param system The core banking system containing all users and their transactions.
     * @param command The command input containing metadata
     *                like the email of the user and timestamp.
     * @param output The array node where the result will be added.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode objectNode = mapper.createObjectNode();
        objectNode.put("command", command.getCommand());
        ArrayNode transactions = mapper.createArrayNode();

        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                for (Transaction transaction : user.getTransactions()) {
                    ObjectNode transactionNode = mapper.createObjectNode();
                    transactionNode.put("timestamp", transaction.getTimestamp());
                    transactionNode.put("description", transaction.getDescription());

                    if (transaction.getReceiverIBAN() != null) {
                        transactionNode.put("receiverIBAN", transaction.getReceiverIBAN());
                    }
                    if (transaction.getSenderIBAN() != null) {
                        transactionNode.put("senderIBAN", transaction.getSenderIBAN());
                    }

                    if (transaction.getAmount() != null) {
                        transactionNode.put("amount", transaction.getAmount());
                    }

                    if (transaction.getOnlinePaymentAmount() != 0) {
                        transactionNode.put("amount", transaction.getOnlinePaymentAmount());
                    }

                    if (transaction.getTransferType() != null) {
                        transactionNode.put("transferType", transaction.getTransferType());
                    }

                    if (transaction.getCard() != null) {
                        transactionNode.put("card", transaction.getCard());
                    }

                    if (transaction.getCardHolder() != null) {
                        transactionNode.put("cardHolder", transaction.getCardHolder());
                    }

                    if (transaction.getAccount() != null) {
                        transactionNode.put("account", transaction.getAccount());
                    }

                    if (transaction.getCurrency() != null) {
                        transactionNode.put("currency", transaction.getCurrency());
                    }

                    if (transaction.getInvolvedAccounts() != null) {
                        ArrayNode involvedAccountsNode = mapper.createArrayNode();
                        for (String IBAN : transaction.getInvolvedAccounts()) {
                            involvedAccountsNode.add(IBAN);
                        }
                        transactionNode.set("involvedAccounts", involvedAccountsNode);
                    }

                    if (transaction.getCommerciant() != null) {
                        transactionNode.put("commerciant", transaction.getCommerciant());
                    }

                    transactions.add(transactionNode);
                }
            }
        }
        objectNode.set("output", transactions);
        objectNode.put("timestamp", command.getTimestamp());
        output.add(objectNode);
    }
}
