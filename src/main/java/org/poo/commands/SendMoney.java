package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;

public class SendMoney implements Command{

    /**
     * Executes the "send money" command. This will transfer a specified amount from the sender's account to the receiver's account.
     * The function performs validation of the accounts and balances before proceeding with the transaction.
     *
     * @param system The banking system containing user data and account details.
     * @param command The command input containing information about the transaction.
     * @param output The output node to store the result of the execution.
     */
    @Override
    public void execute(BankingCore system, CommandInput command, ArrayNode output) {
        if (!command.getAccount().contains("RO")) {
            return;
        }

        Account senderAccount = new Account();
        User sender = new User();
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())) {
                sender = user;
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(command.getAccount())) {
                        senderAccount = account;
                    }
                }
            }
        }

        Account recieverAccount = new Account();
        User receiver = new User();
        for (User user : system.getUsers()) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(command.getReceiver())) {
                    recieverAccount = account;
                    receiver = user;
                } else if (account.getAlias() != null && account.getAlias().equals(command.getReceiver())) {
                    recieverAccount = account;
                    receiver = user;
                }
            }
        }
        if (recieverAccount.getIBAN() == null) {
            return;
        }

        double exchangeRate = system.getConversionRate().findConversionRate(senderAccount.getCurrency(), recieverAccount.getCurrency());
        double moneyInRecieverCurrency = command.getAmount() * exchangeRate;

        if (senderAccount.getBalance() < command.getAmount()) {
            Transaction transaction = new Transaction();
            transaction.setTimestamp(command.getTimestamp());
            transaction.setDescription("Insufficient funds");
            sender.getTransactions().add(transaction);
            return;
        }

        senderAccount.setBalance(senderAccount.getBalance() - command.getAmount());
        recieverAccount.setBalance(recieverAccount.getBalance() + moneyInRecieverCurrency);

        Transaction transaction = new Transaction();
        transaction.setTimestamp(command.getTimestamp());
        transaction.setDescription(command.getDescription());
        transaction.setSenderIBAN(senderAccount.getIBAN());
        transaction.setReceiverIBAN(recieverAccount.getIBAN());
        transaction.setAmount("" + command.getAmount() + " " + senderAccount.getCurrency());

        transaction.setTransferType("sent");
        sender.getTransactions().add(transaction);
    }
}
