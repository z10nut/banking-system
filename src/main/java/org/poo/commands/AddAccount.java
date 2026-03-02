package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.accounts.SavingsAccount;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;
import org.poo.transactions.Transaction;
import org.poo.user.User;
import org.poo.utils.Utils;

/**
 * This class represents the command for adding a new account to a user's
 * profile in the banking system.
 * It supports adding both "classic" and "savings" accounts, and generates
 * an IBAN for the new account.
 */
public class AddAccount implements Command {

    /**
     * Executes the "add account" command. This method adds a new account
     * (either "classic" or "savings")
     * to the specified user's profile based on the command input.
     * The new account is initialized with a balance of 0
     * and the specified currency and account limit.
     *
     * @param system The core banking system containing all users and their accounts.
     * @param command The command input containing metadata such as the user's email,
     *                the account type, and the currency.
     * @param output The array node where the result will be added (though it
     *               is not used in this implementation).
     */
    @Override
    public void execute(final BankingCore system, final CommandInput command,
                        final ArrayNode output) {
        String iban = Utils.generateIBAN();
        Transaction transaction = new Transaction();
        for (User user : system.getUsers()) {
            if (user.getEmail().equals(command.getEmail())
                    && command.getAccountType().equals("classic")) {
                Account account = new Account();
                account.setType(command.getAccountType());
                account.setIBAN(iban);
                account.setBalance(0.0);
                account.setCurrency(command.getCurrency());
                account.setAccountLimit(0.0);
                user.getAccounts().add(account);

                transaction.createAccountTransaction(command);
                user.getTransactions().add(transaction);
            } else if (user.getEmail().equals(command.getEmail())
                    && command.getAccountType().equals("savings")) {
                SavingsAccount savingsAccount = new SavingsAccount();
                savingsAccount.setType(command.getAccountType());
                savingsAccount.setIBAN(iban);
                savingsAccount.setBalance(0.0);
                savingsAccount.setCurrency(command.getCurrency());
                savingsAccount.setAccountLimit(0.0);
                user.getAccounts().add(savingsAccount);

                transaction.createAccountTransaction(command);
                user.getTransactions().add(transaction);
            }
        }
    }
}
