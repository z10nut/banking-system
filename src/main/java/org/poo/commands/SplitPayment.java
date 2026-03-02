package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;

public class SplitPayment implements Command {

    /**
     * Executes the split payment command by distributing the payment
     * amount across specified accounts.
     * @param system The system containing user data and banking details.
     * @param command The command input containing payment details.
     * @param output The output node to store the result of the execution.
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        double amount = command.getAmount() / command.getAccounts().size();
        Transaction transaction = new Transaction();
        for (String accountSplitPayment : command.getAccounts()) {
            for (User user : system.getUsers()) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(accountSplitPayment)) {
                        if (system.canPaySplitPayment(system, command).isBlank()) {
                            if (account.getCurrency().equals(command.getCurrency())) {
                                account.setBalance(account.getBalance() - amount);
                                transaction.setTimestamp(command.getTimestamp());
                                transaction.setDescription(String.format("%s %.2f %s",
                                        "Split payment of", command.getAmount(),
                                        command.getCurrency()));
                                transaction.setCurrency(command.getCurrency());
                                transaction.setOnlinePaymentAmount(amount);
                                transaction.setInvolvedAccounts(command.getAccounts());
                                user.getTransactions().add(transaction);
                                System.out.println("Succes din aceeasi moneda");
                                break;
                            } else {
                                double exchangeRate = system.getConversionRate().findConversionRate(
                                        command.getCurrency(), account.getCurrency());
                                account.setBalance(account.getBalance() - amount * exchangeRate);
                                transaction.setTimestamp(command.getTimestamp());
                                transaction.setDescription(String.format("%s %.2f %s",
                                        "Split payment of", command.getAmount(), command.getCurrency()));
                                transaction.setCurrency(command.getCurrency());
                                transaction.setOnlinePaymentAmount(amount);
                                transaction.setInvolvedAccounts(command.getAccounts());
                                user.getTransactions().add(transaction);
                                System.out.println("Succes din monede diferite");
                                break;
                            }
                        } else {
                            System.out.println("Fail");
                        }
                    }
                }
            }
        }
    }
}
